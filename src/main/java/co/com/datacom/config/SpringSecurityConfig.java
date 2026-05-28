package co.com.datacom.config;

import co.com.datacom.config.filter.JwtAuthenticationFilter;
import co.com.datacom.config.filter.JwtValidationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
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
                .requestMatchers("/jac/*").permitAll()
                // Dashboard legacy (Vue PageHome / widgets): agregados públicos sin JWT
                .requestMatchers(HttpMethod.GET, "/encuesta/total-encuestas-modulos").permitAll()
                .requestMatchers(HttpMethod.GET, "/encuesta/encuestas-por-departamentos").permitAll()
                // .requestMatchers("/api/supply-order/*").permitAll()
                .requestMatchers("/api/users").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/v1/terceros").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/v1/terceros").permitAll()
                .requestMatchers("/api/v1/ordenes-compra/**").permitAll()
                .requestMatchers("/api/v1/solicitudes-terrestre/**").permitAll()
                .requestMatchers(new AntPathRequestMatcher("/api/v1/cost-center/**")).permitAll()
                .requestMatchers(new AntPathRequestMatcher("/api/v1/budget/**")).permitAll()
                // .requestMatchers("/api/users").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/api/users").hasAnyRole("USER", "ADMIN")
                .anyRequest().authenticated())
                .addFilter(new JwtAuthenticationFilter(authenticationManager()))
                .addFilter(new JwtValidationFilter(authenticationManager()))
                .csrf(config -> config.disable())
                .cors(Customizer.withDefaults())
                .sessionManagement(management -> management.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .build();
    }

    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(
                Arrays.asList("http://localhost:8080", "http://localhost:4422", "http://localhost:4423"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));
        configuration.setAllowedHeaders(
                Arrays.asList("Authorization", "Content-Type", "Origin", "Accept", "X-Requested-With", "X-Tenantid"));
        configuration.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
