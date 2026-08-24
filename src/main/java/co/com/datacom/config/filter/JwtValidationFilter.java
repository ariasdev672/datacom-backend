package co.com.datacom.config.filter;

import co.com.datacom.config.SimpleGrantedAuthorityJsonCreator;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static co.com.datacom.config.filter.TokenJwtConfig.CONTENT_TYPE;
import static co.com.datacom.config.filter.TokenJwtConfig.HEADER_AUTHORIZATION;
import static co.com.datacom.config.filter.TokenJwtConfig.SECRET_KEY;

@Slf4j
public class JwtValidationFilter extends BasicAuthenticationFilter {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final JwtTokenBlacklistService blacklistService = new JwtTokenBlacklistService();

    public JwtValidationFilter(AuthenticationManager authenticationManager) {
        super(authenticationManager);
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain) throws ServletException, IOException {

        String method = request.getMethod();
        String uri = request.getRequestURI();
        String clientIp = getClientIp(request);
        String requestId = UUID.randomUUID().toString();

        MDC.put("requestId", requestId);
        MDC.put("clientIp", clientIp);
        MDC.put("method", method);
        MDC.put("uri", uri);

        try {
            if (isPublicEndpoint(uri)) {
                log.debug("Endpoint publico`, omitiendo validacion de token JWT", uri);
                chain.doFilter(request, response);
                return;
            }


            if (!JwtTokenExtractor.hasTokenCandidate(request)) {
                log.warn("No se encontro token para: {} {}", method, uri);
                sendAuthenticationError(response, HttpStatus.UNAUTHORIZED, "Token JWT ausente",
                        TokenErrorType.TOKEN_EMPTY.getCode());
                return;
            }


            String token = JwtTokenExtractor.resolveToken(request);
            if(token == null || token.isBlank() || isPlaceholderToken(token)){
                log.warn("Token vacio o placeholder recibido en {} {}", method, uri);
                sendAuthenticationError(response, HttpStatus.UNAUTHORIZED, "Token JWT invalido o vacío",
                        TokenErrorType.HEADER_MISSING.getCode());
                return;
            }

            try {
                TokenValidationResult result = validateToken(token, request);
                if (result == null || !result.isValid()) {
                    if (result != null) {
                        log.warn("Token inválido en {} {}: {}", method, uri, result.getTechnicalDetails());
                        sendSecurityErrorResponse(response, result);
                        logSecurityEvent(result, clientIp, uri);
                    } else {
                        log.error("Token válido pero no se pudo crear autenticación en {} {}", method, uri);
                        sendAuthenticationError(response, HttpStatus.INTERNAL_SERVER_ERROR, "Error al validar token",
                                TokenErrorType.VALIDATION_ERROR.getCode());
                    }
                    return;
                }

                authenticateUser(result.getUsername(), result.getAuthorities(), request);
                log.info("Usuario autenticado: {} - Roles: {} - {} {}", result.getUsername(),
                        result.getAuthorities(), method, uri);
                chain.doFilter(request, response);
            } catch (ExpiredJwtException e) {
                log.warn("Token expirado en {} {}: {}", method, uri, e.getMessage());
                sendAuthenticationError(response, HttpStatus.UNAUTHORIZED, "Token JWT expirado",
                        TokenErrorType.TOKEN_EXPIRED.getCode());
                return;
            }
        } catch (Exception e) {
            log.error("Error no controlado en filtro JWT [RequestId: {}]: {}", requestId, e.getMessage(), e);
            sendGenericErrorResponse(response, "Error interno en autenticación");
        } finally {
            MDC.clear();
        }
    }


    private boolean isPublicEndpoint(String uri) {
        return uri.equals("/purchasers") ||
                uri.equals("/auth/login") ||
                uri.equals("/auth/register") ||
                uri.startsWith("/actuator/health") ||
                uri.startsWith("/swagger-ui") ||
                uri.startsWith("/v3/api-docs");
    }
    
     private boolean isPlaceholderToken(String token) {
        // Tokens comunes de pruebas o placeholders
        return token.equals("test") ||
               token.equals("test-token") ||
               token.equals("token") ||
               token.equals("placeholder") ||
               token.matches("^\\s*$");
    }

    private TokenValidationResult validateTokenHeader(String token) {
        if (token == null || token.isBlank()) {
            return TokenValidationResult.error(
                    TokenErrorType.TOKEN_EMPTY,
                    "El token no puede estar vacío",
                    "Token ausente después de extraer el header Authorization",
                    "TOKEN VACÍO");
        }

        if (token.length() < 20) {
            return TokenValidationResult.error(
                    TokenErrorType.TOKEN_EMPTY,
                    "El token no puede estar vacío",
                    "Token con longitud insuficiente: " + token.length() + " caracteres",
                    "TOKEN VACÍO O MUY CORTO");
        }

        return TokenValidationResult.success();
    }

    private TokenValidationResult validateToken(String token, HttpServletRequest request) {
        try {
            if (blacklistService.isTokenBlacklisted(token)) {
                return TokenValidationResult.error(
                        TokenErrorType.TOKEN_BLACKLISTED,
                        "Token ha sido revocado",
                        "El token fue invalidado previamente (logout o revocación)",
                        "TOKEN REVOCADO");
            }

            Claims claims;
            try {
                claims = Jwts.parser()
                        .verifyWith(SECRET_KEY)
                        .build()
                        .parseSignedClaims(token)
                        .getPayload();
            } catch (ExpiredJwtException e) {
                throw e;
            } catch (JwtException e) {
                return TokenValidationResult.error(
                        TokenErrorType.INVALID_SIGNATURE,
                        "Token inválido o firma incorrecta",
                        analyzeJwtException(e, token),
                        "FIRMA INVÁLIDA");
            }

            if (claims == null || claims.isEmpty()) {
                return TokenValidationResult.error(
                        TokenErrorType.EMPTY_CLAIMS,
                        "El token no contiene claims",
                        "El payload del token está vacío",
                        "CLAIMS VACÍOS");
            }

            Date expiration = claims.getExpiration();
            if (expiration == null) {
                return TokenValidationResult.error(
                        TokenErrorType.NO_EXPIRATION,
                        "Token sin fecha de expiración",
                        "El token no contiene claim 'exp'",
                        "SIN EXPIRACIÓN");
            }

            if (expiration.before(new Date())) {
                return TokenValidationResult.error(
                        TokenErrorType.TOKEN_EXPIRED,
                        "Token expirado",
                        "El token expiró el: " + expiration,
                        "TOKEN EXPIRADO");
            }

            String username = claims.getSubject();
            if (username == null || username.isBlank()) {
                return TokenValidationResult.error(
                        TokenErrorType.MISSING_SUBJECT,
                        "Token no contiene subject",
                        "El claim 'sub' (username) no está presente o está vacío",
                        "SIN SUBJECT");
            }

            Object authoritiesObj = claims.get("authorites");
            if (authoritiesObj == null) {
                authoritiesObj = claims.get("authorities");
            }
            if (authoritiesObj == null) {
                return TokenValidationResult.error(
                        TokenErrorType.MISSING_AUTHORITIES,
                        "Token no contiene authorities",
                        "El claim 'authorities' no está presente",
                        "SIN AUTHORITIES");
            }

            List<GrantedAuthority> authorities;
            try {
                authorities = parseAuthorities(authoritiesObj);
            } catch (Exception e) {
                return TokenValidationResult.error(
                        TokenErrorType.INVALID_AUTHORITIES,
                        "Formato de authorities inválido",
                        "Error parseando authorities: " + e.getMessage(),
                        "AUTHORITIES INVÁLIDAS");
            }

            if (authorities.isEmpty()) {
                return TokenValidationResult.error(
                        TokenErrorType.EMPTY_AUTHORITIES,
                        "Token sin roles",
                        "El token no contiene ningún rol o autoridad",
                        "SIN ROLES");
            }

            return TokenValidationResult.success(claims, username, authorities);
        } catch (Exception e) {
            log.error("Error inesperado validando token para {}", request.getRequestURI(), e);
            return TokenValidationResult.error(
                    TokenErrorType.VALIDATION_ERROR,
                    "Error validando token",
                    "Error inesperado: " + e.getMessage(),
                    "ERROR DE VALIDACIÓN");
        }
    }

    private String analyzeJwtException(JwtException e, String token) {
        StringBuilder analysis = new StringBuilder();
        analysis.append("Tipo: ").append(e.getClass().getSimpleName());
        analysis.append(" - ").append(e.getMessage());

        if (e instanceof MalformedJwtException) {
            analysis.append(" - Token mal formado");
            String[] parts = token.split("\\.");
            analysis.append(" (Número de partes: ").append(parts.length).append(")");
        } else if (e instanceof SignatureException) {
            analysis.append(" - Firma inválida");
        } else if (e instanceof ExpiredJwtException expiredJwtException) {
            analysis.append(" - Token expiró en: ").append(expiredJwtException.getClaims().getExpiration());
        } else if (e instanceof UnsupportedJwtException) {
            analysis.append(" - Token no soportado");
        }

        return analysis.toString();
    }

    private List<GrantedAuthority> parseAuthorities(Object authoritiesObj) throws IOException {
        if (authoritiesObj instanceof String authStr) {
            return parseAuthoritiesFromString(authStr);
        }

        if (authoritiesObj instanceof Collection<?> collection) {
            List<GrantedAuthority> authorities = new ArrayList<>();
            for (Object item : collection) {
                authorities.addAll(parseAuthorities(item));
            }
            return authorities;
        }

        if (authoritiesObj instanceof Map<?, ?> map) {
            Object auth = map.get("authority");
            if (auth != null) {
                return List.of(new SimpleGrantedAuthority(normalizeAuthorityForSpring(auth.toString())));
            }
        }

        return parseAuthoritiesFromString(String.valueOf(authoritiesObj));
    }

    private List<GrantedAuthority> parseAuthoritiesFromString(String authStr) throws IOException {
        if (authStr == null || authStr.isBlank() || "null".equalsIgnoreCase(authStr)) {
            return Collections.emptyList();
        }

        try {
            SimpleGrantedAuthority[] parsed = objectMapper
                    .addMixIn(SimpleGrantedAuthority.class, SimpleGrantedAuthorityJsonCreator.class)
                    .readValue(authStr.getBytes(StandardCharsets.UTF_8), SimpleGrantedAuthority[].class);

            List<GrantedAuthority> authorities = new ArrayList<>();
            for (SimpleGrantedAuthority authority : parsed) {
                authorities.add(new SimpleGrantedAuthority(
                        normalizeAuthorityForSpring(authority.getAuthority())));
            }
            return authorities;
        } catch (IOException e) {
            log.warn("Error parseando authorities como JSON, intentando como string simple: {}", e.getMessage());
            String[] parts = authStr.replaceAll("[\\[\\]\"]", "").split(",");
            List<GrantedAuthority> result = new ArrayList<>();
            for (String part : parts) {
                if (!part.isBlank()) {
                    result.add(new SimpleGrantedAuthority(normalizeAuthorityForSpring(part.trim())));
                }
            }
            return result;
        }
    }

    private boolean requiresAuthentication(HttpServletRequest request) {
        if (!"POST".equalsIgnoreCase(request.getMethod())) {
            return false;
        }
        String path = request.getServletPath();
        if (path == null || path.isBlank()) {
            path = request.getRequestURI();
        }
        if (path != null && path.length() > 1 && path.endsWith("/")) {
            path = path.substring(0, path.length() - 1);
        }
        return "/api/purchasers".equals(path);
    }

    private String previewHeader(String header) {
        if (header == null) {
            return "null";
        }
        return header.length() > 30 ? header.substring(0, 30) + "..." : header;
    }

    private void authenticateUser(
            String username,
            List<GrantedAuthority> authorities,
            HttpServletRequest request) {
        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(username, null, authorities);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        log.debug("Usuario autenticado: {} - Roles: {} - URI: {}",
                username, authorities, request.getRequestURI());
    }

    private void sendSecurityErrorResponse(HttpServletResponse response, TokenValidationResult result)
            throws IOException {
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType(CONTENT_TYPE);

        Map<String, Object> errorBody = new LinkedHashMap<>();
        errorBody.put("timestamp", Instant.now().toString());
        errorBody.put("status", HttpStatus.UNAUTHORIZED.value());
        errorBody.put("error", "Unauthorized");
        errorBody.put("message", result.getUserMessage());
        errorBody.put("errorCode", result.getErrorType().getCode());
        errorBody.put("requestId", MDC.get("requestId"));
        errorBody.put("debug", result.getTechnicalDetails());

        response.getWriter().write(objectMapper.writeValueAsString(errorBody));
    }

    private void sendGenericErrorResponse(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.setContentType(CONTENT_TYPE);

        Map<String, Object> errorBody = new LinkedHashMap<>();
        errorBody.put("timestamp", Instant.now().toString());
        errorBody.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        errorBody.put("error", "Internal Server Error");
        errorBody.put("message", message);
        errorBody.put("requestId", MDC.get("requestId"));

        response.getWriter().write(objectMapper.writeValueAsString(errorBody));
    }

    private void logSecurityEvent(TokenValidationResult result, String clientIp, String uri) {
        String logMessage = String.format(
                "Evento de seguridad - IP: %s - URI: %s - Tipo: %s - Categoría: %s - Detalle: %s",
                clientIp,
                uri,
                result.getErrorType().name(),
                result.getErrorType().getCategory(),
                result.getTechnicalDetails());

        if (result.getErrorType().getSeverity() >= 8) {
            log.error("{}", logMessage);
        } else if (result.getErrorType().getSeverity() >= 5) {
            log.warn("{}", logMessage);
        } else {
            log.info("{}", logMessage);
        }
    }

    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        return ip;
    }

    private static String normalizeAuthorityForSpring(String authority) {
        if (authority == null || authority.isBlank()) {
            return "ROLE_USER";
        }
        String normalized = authority.trim();
        if (normalized.startsWith("ROLE_")) {
            return normalized;
        }
        return "ROLE_" + normalized;
    }

    private void sendAuthenticationError(HttpServletResponse response, String message) throws IOException {
        sendAuthenticationError(response, HttpStatus.UNAUTHORIZED, message, TokenErrorType.HEADER_MISSING.getCode());
    }

    private void sendAuthenticationError(
            HttpServletResponse response,
            HttpStatus status,
            String message,
            String errorCode) throws IOException {
        response.setStatus(status.value());
        response.setContentType(CONTENT_TYPE);

        Map<String, Object> errorResponse = new LinkedHashMap<>();
        errorResponse.put("timestamp", Instant.now().toString());
        errorResponse.put("status", status.value());
        errorResponse.put("error", status.getReasonPhrase());
        errorResponse.put("message", message);
        errorResponse.put("errorCode", errorCode);
        errorResponse.put("requestId", MDC.get("requestId"));

        response.getWriter().write(objectMapper.writeValueAsString(errorResponse));
    }
}
