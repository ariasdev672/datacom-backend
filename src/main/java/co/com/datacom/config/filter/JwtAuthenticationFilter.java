package co.com.datacom.config.filter;

import co.com.datacom.entity.CustomUserDetail;
import co.com.datacom.entity.User;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.IOException;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import static co.com.datacom.config.filter.TokenJwtConfig.*;
@Slf4j
public class JwtAuthenticationFilter extends UsernamePasswordAuthenticationFilter {
    private AuthenticationManager authenticationManager;


    public JwtAuthenticationFilter(AuthenticationManager authManager){
        this.authenticationManager = authManager;
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {
        User user = null;
        String username = null;
        String password = null;
        try {
            user = new ObjectMapper().readValue(request.getInputStream(), User.class);

            if(user == null){
                throw new AuthenticationException("No se pudo deserializar el usuario") {};
            }

            username = user.getUsername();
            password = user.getPassword();

            if(username == null || username.trim().isEmpty()){
                throw new AuthenticationException("El nombre de usuario es requirido") {};
            }

            if(password == null || password.trim().isEmpty()){
                throw new AuthenticationException("La contraseña es requerida") {};
            }
        } catch (StreamReadException e) {
            log.error("StreamReadException: " + e.getMessage());
            throw new AuthenticationException("Formato JSON inválido en la petición") {};
        } catch (DatabindException e) {
            log.error("DatabindException: " + e.getMessage());
            throw new AuthenticationException("Error al mapear los datos del usuario") {};
        } catch (IOException e) {
            log.error("IOException: " + e.getMessage());
            throw new AuthenticationException("Error al leer la petición de autenticación") {};
        }

        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(username, password);
        try{
            return authenticationManager.authenticate(authenticationToken);
        } catch (AuthenticationException e){
            logger.error("Error de autenticación para usuario {}: {}");
            throw e;
        } catch (Exception e){
            logger.error("Error inesperado durante la autenticación: {}" + username + e.getMessage());
            throw new AuthenticationException("Error interno al procesar la autenticación") {};
        }
    }

    @Override
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain, Authentication authResult) throws IOException, ServletException {
        //org.springframework.security.core.userdetails.User user = (org.springframework.security.core.userdetails.User) authResult.getPrincipal();
        try{
            CustomUserDetail user = (CustomUserDetail) authResult.getPrincipal();
            String username = user.getUsername();
            String tenantId = user.getTenant();
            Long userId = user.getUserId();
            Collection<? extends GrantedAuthority> roles = authResult.getAuthorities();

            // Convertir roles a JSON con manejo de error especifico.
            String rolesJson;
            try{
                rolesJson = new ObjectMapper().writeValueAsString(roles);
            } catch (IOException e) {
                throw new IOException("Error al serializar los roles del usuario",e);
            }


            Claims claims;
            try{
                claims = Jwts.claims()
                    .add("authorites", rolesJson)
                    .add("userId", userId)
                    .build();
            }
            catch (Exception e){
                throw new ServletException("Error al construir los claims del JWT");
            }

            String token;
            try{
                token = Jwts.builder()
                    .subject(username)
                    .claims(claims)
                    .expiration(new Date(System.currentTimeMillis() + 43200000))
                    .issuedAt(new Date())
                    .signWith(SECRET_KEY)
                    .compact();
            } catch(Exception e){
                throw new ServletException("Error al generar el token JWT", e);
            }

            try{
                response.addHeader(HEADER_AUTHORIZATION, PREFIX_TOKEN + token);
            } catch (Exception e){
                throw new ServletException("Error al agregar el header de autorizacion", e);
            }

            Map<String, Object> body = new HashMap<>();
            body.put("token", token);
            body.put("username", username);
            body.put("tenant", tenantId);
            body.put("userId", userId);
            body.put("message", String.format("Hola %s has iniciado sesión con éxito!", username));

            try{
                response.getWriter().write(new ObjectMapper().writeValueAsString(body));
                response.setContentType(CONTENT_TYPE);
                response.setStatus(200);
            }
            catch (IOException e){
                throw new IOException("Error al escribir la respuesta HTTP", e);
            }
        } catch(IOException e){
            response.setStatus(500);
            response.setContentType(CONTENT_TYPE);
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error de entrada/salida");
            error.put("message", "Error al procesar la autenticación");
            error.put("details", e.getMessage());
            response.getWriter().write(new ObjectMapper().writeValueAsString(error));
        }
    }

    @Override
    protected void unsuccessfulAuthentication(HttpServletRequest request, HttpServletResponse response, AuthenticationException failed) throws IOException, ServletException {
        Map<String, String> body = new HashMap<>();
        body.put("message", "Error en la autenticación, username o password incorrectos!");
        body.put("error", failed.getMessage());

        response.getWriter().write(new ObjectMapper().writeValueAsString(body));
        response.setContentType(CONTENT_TYPE);
        response.setStatus(401);
    }
}
