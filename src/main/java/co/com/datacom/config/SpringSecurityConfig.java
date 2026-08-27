package co.com.datacom.config;

import co.com.datacom.config.filter.JwtAuthenticationFilter;
import co.com.datacom.config.filter.JwtEmptyTokenValidationFilter;
import co.com.datacom.config.filter.JwtValidationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import org.springframework.security.config.Customizer;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import jakarta.servlet.http.HttpServletResponse;
import java.util.Arrays;

@EnableMethodSecurity(prePostEnabled = true) // Para activar las anotaciones de seguridad en el controller
@Configuration
public class SpringSecurityConfig {

    @Autowired
    private AuthenticationConfiguration authenticationConfiguration;

    AuthenticationManager authenticationManager() throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        
        return http.authorizeHttpRequests((authz) -> authz
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/login").permitAll()
                .requestMatchers("/jac/*").permitAll()
                // Dashboard legacy (Vue PageHome / widgets): agregados públicos sin JWT
                .requestMatchers(HttpMethod.GET, "/encuesta/total-encuestas-modulos").permitAll()
                .requestMatchers(HttpMethod.GET, "/encuesta/encuestas-por-departamentos").permitAll()
                // .requestMatchers("/api/supply-order/*").permitAll()
                .requestMatchers("/api/users").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/v1/terceros").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/v1/terceros", "/api/v1/terceros/*").permitAll()
                .requestMatchers("/api/v1/solicitudes-terrestre/**").permitAll()
                .requestMatchers(new AntPathRequestMatcher("/api/v1/cost-center/**")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/api/v1/budget/**")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/api/v1/colaborador-permisos/**"))
                        .permitAll()
                .requestMatchers(HttpMethod.GET, "/api/purchasers", "/api/purchasers/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/purchasers", "/api/purchasers/").authenticated()

                .requestMatchers("/parametro/**").permitAll()
                .requestMatchers(new AntPathRequestMatcher("/api/v1/colaborador-asignaciones/**"))
                        .hasAnyRole("USER", "ADMIN")
                .requestMatchers(new AntPathRequestMatcher("/api/v1/aprobadores/**"))
                        .hasAnyRole("USER", "ADMIN")
                .requestMatchers(new AntPathRequestMatcher("/api/v1/colaboradores/**"))
                        .hasAnyRole("USER", "ADMIN")
                .requestMatchers(new AntPathRequestMatcher("/api/user-access/**"))
                        .hasAnyRole("USER", "ADMIN")
                .requestMatchers(new AntPathRequestMatcher("/api/v1/departments/**"))
                        .hasAnyRole("USER", "ADMIN")
                .requestMatchers(new AntPathRequestMatcher("/api/v1/user-search/**"))
                        .hasAnyRole("USER", "ADMIN")
                .requestMatchers(new AntPathRequestMatcher("/api/v1/colaborador-rutas/**"))
                        .hasAnyRole("USER", "ADMIN")
                // .requestMatchers("/api/users").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/api/users").hasAnyRole("USER", "ADMIN")
                .anyRequest().authenticated())
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((request, response, authException) -> {
                            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                            response.getWriter().write(
                                    "{\"error\":\"No autenticado\",\"message\":\"Se requiere un token JWT válido\"}");
                        })
                        .accessDeniedHandler((request, response, accessDeniedException) -> {
                            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                            response.getWriter().write(
                                    "{\"error\":\"Acceso denegado\",\"message\":\"No tiene permisos para esta operación\"}");
                        }))
                .addFilter(new JwtAuthenticationFilter(authenticationManager()))
                .addFilter(new JwtValidationFilter(authenticationManager()))
                .addFilterBefore(new JwtEmptyTokenValidationFilter(), JwtValidationFilter.class)
                .csrf(config -> config.disable())
                .cors(Customizer.withDefaults())
                .sessionManagement(management -> management.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .build();
    }

    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOriginPatterns(
                Arrays.asList("http://localhost:*", "http://127.0.0.1:*"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("*"));
        configuration.setExposedHeaders(Arrays.asList("Authorization"));
        configuration.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
