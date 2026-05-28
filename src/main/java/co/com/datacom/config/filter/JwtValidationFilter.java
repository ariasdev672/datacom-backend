package co.com.datacom.config.filter;

import co.com.datacom.config.SimpleGrantedAuthorityJsonCreator;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static co.com.datacom.config.filter.TokenJwtConfig.*;

public class JwtValidationFilter extends BasicAuthenticationFilter {
    public JwtValidationFilter(AuthenticationManager authenticationManager) {
        super(authenticationManager);
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws IOException, ServletException {
        String header = request.getHeader(HEADER_AUTHORIZATION);
        if(header == null || !header.startsWith(PREFIX_TOKEN)){
            chain.doFilter(request, response);
            return;
        }
        String token = header.replace(PREFIX_TOKEN, "");
        try {
            Claims claims = Jwts.parser().verifyWith(SECRET_KEY).build().parseSignedClaims(token).getPayload();
            String username = claims.getSubject();

            if (claims == null || claims.size() == 0) {
                sendErrorResponse(response, "El token no contiene información válida");
                return;
            }

            logger.info("Claims del token: {}" + claims.keySet());
            if(username == null || username.isEmpty()){
               sendErrorResponse(response, "Token no contiene username");
               return;
            }

            logger.info("Auth Claims: " + claims.get("authorites"));
            Object authClaims = claims.get("authorites");
            if(authClaims == null){
                logger.error("Token no contiene claim 'authorities'");
                sendErrorResponse(response, "Token no contiene información de roles");
                return;
            }

            SimpleGrantedAuthority[] parsed = new ObjectMapper()
                    .addMixIn(SimpleGrantedAuthority.class, SimpleGrantedAuthorityJsonCreator.class)
                    .readValue(authClaims.toString().getBytes(StandardCharsets.UTF_8), SimpleGrantedAuthority[].class);

            List<GrantedAuthority> authoritiesList = new ArrayList<>(parsed.length);
            for (SimpleGrantedAuthority a : parsed) {
                authoritiesList.add(new SimpleGrantedAuthority(normalizeAuthorityForSpring(a.getAuthority())));
            }

            UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken =
                    new UsernamePasswordAuthenticationToken(username, null, authoritiesList);
            SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
            chain.doFilter(request, response);
        }catch (JwtException e){
            Map<String, String> body = new HashMap<>();
            body.put("Error", e.getMessage());
            body.put("message", "El token es inválido!");
            response.getWriter().write(new ObjectMapper().writeValueAsString(body));
            response.setContentType(CONTENT_TYPE);
            response.setStatus(HttpStatus.UNAUTHORIZED.value());

        }
    }

    private void sendErrorResponse(HttpServletResponse response, String message) throws IOException {
        Map<String, String> body = new HashMap<>();
        body.put("error", "Authentication Error");
        body.put("message", message);

        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType(CONTENT_TYPE);
        response.getWriter().write(new ObjectMapper().writeValueAsString(body));
    }

    /** Compatibilidad con tokens emitidos antes de normalizar ROLE_ en el login. */
    private static String normalizeAuthorityForSpring(String authority) {
        if (authority == null || authority.isBlank()) {
            return "ROLE_USER";
        }
        String a = authority.trim();
        if (a.startsWith("ROLE_")) {
            return a;
        }
        return "ROLE_" + a;
    }
}
