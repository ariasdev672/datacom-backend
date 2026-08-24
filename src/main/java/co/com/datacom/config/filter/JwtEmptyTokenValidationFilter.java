package co.com.datacom.config.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

import static co.com.datacom.config.filter.TokenJwtConfig.CONTENT_TYPE;

/**
 * Rechaza tokens vacíos o placeholder ({@code Bearer }, {@code null}, {@code undefined})
 * antes de la validación completa en {@link JwtValidationFilter}.
 */
@Slf4j
public class JwtEmptyTokenValidationFilter extends OncePerRequestFilter {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain) throws ServletException, IOException {

        String method = request.getMethod();
        String uri = request.getRequestURI();

        try {
            if (!JwtTokenExtractor.hasTokenCandidate(request)) {
                chain.doFilter(request, response);
                return;
            }

            String token = JwtTokenExtractor.resolveToken(request);
            if (token == null || token.isBlank() || isPlaceholderToken(token)) {
                log.warn("Token vacío recibido en {} {} - rechazando antes de validar JWT", method, uri);
                sendEmptyTokenResponse(response);
                return;
            }

            chain.doFilter(request, response);
        } catch (IOException e) {
            log.error("Error de I/O validando token vacío en {} {}: {}", method, uri, e.getMessage(), e);
            throw e;
        } catch (ServletException e) {
            log.error("Error de servlet validando token vacío en {} {}: {}", method, uri, e.getMessage(), e);
            throw e;
        } catch (IllegalArgumentException e) {
            log.warn("Token con formato no procesable en {} {}: {}", method, uri, e.getMessage());
            sendAuthenticationError(response, HttpStatus.UNAUTHORIZED, "Token JWT con formato inválido",
                    TokenErrorType.INVALID_PREFIX.getCode());
        } catch (Exception e) {
            log.error("Error inesperado validando token vacío en {} {}: {}", method, uri, e.getMessage(), e);
            sendAuthenticationError(response, HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error interno al validar el token", TokenErrorType.VALIDATION_ERROR.getCode());
        }
    }

    private boolean isPlaceholderToken(String token) {
        return "null".equalsIgnoreCase(token) || "undefined".equalsIgnoreCase(token);
    }

    private void sendEmptyTokenResponse(HttpServletResponse response) throws IOException {
        sendError(response, HttpStatus.UNAUTHORIZED, "El token JWT no puede estar vacío",
                TokenErrorType.TOKEN_EMPTY.getCode());
    }

    private void sendAuthenticationError(
            HttpServletResponse response,
            HttpStatus status,
            String message,
            String errorCode) throws IOException {
        if (response.isCommitted()) {
            log.warn("No se puede escribir error de autenticación: la respuesta ya fue enviada");
            return;
        }
        sendError(response, status, message, errorCode);
    }

    private void sendError(
            HttpServletResponse response,
            HttpStatus status,
            String message,
            String errorCode) throws IOException {
        response.setStatus(status.value());
        response.setContentType(CONTENT_TYPE);

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", Instant.now().toString());
        body.put("status", status.value());
        body.put("error", status.getReasonPhrase());
        body.put("message", message);
        body.put("errorCode", errorCode);

        response.getWriter().write(objectMapper.writeValueAsString(body));
    }
}
