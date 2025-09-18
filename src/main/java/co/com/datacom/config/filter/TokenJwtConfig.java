package co.com.datacom.config.filter;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;

import javax.crypto.SecretKey;

public class TokenJwtConfig {
    private static final String DLLO_SECRET_KEY = "dev-secret-key-that-is-at-least-32-bytes-123";
    private static final String RAW_SECRET = System.getenv().getOrDefault("JWT_SECRET",
            System.getProperty("JWT_SECRET", DLLO_SECRET_KEY));
    public static final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(RAW_SECRET.getBytes(StandardCharsets.UTF_8));
    public static final String PREFIX_TOKEN = "Bearer ";
    public static final String HEADER_AUTHORIZATION = "Authorization";
    public static final String CONTENT_TYPE = "application/json";
}
