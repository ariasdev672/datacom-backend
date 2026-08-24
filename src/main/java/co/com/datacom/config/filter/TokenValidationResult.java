package co.com.datacom.config.filter;

import io.jsonwebtoken.Claims;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collections;
import java.util.List;

public class TokenValidationResult {

    private final boolean valid;
    private final TokenErrorType errorType;
    private final String userMessage;
    private final String technicalDetails;
    private final String logLabel;
    private final Claims claims;
    private final String username;
    private final List<GrantedAuthority> authorities;

    private TokenValidationResult(
            boolean valid,
            TokenErrorType errorType,
            String userMessage,
            String technicalDetails,
            String logLabel,
            Claims claims,
            String username,
            List<GrantedAuthority> authorities) {
        this.valid = valid;
        this.errorType = errorType;
        this.userMessage = userMessage;
        this.technicalDetails = technicalDetails;
        this.logLabel = logLabel;
        this.claims = claims;
        this.username = username;
        this.authorities = authorities;
    }

    public static TokenValidationResult success() {
        return new TokenValidationResult(true, null, null, null, null, null, null, Collections.emptyList());
    }

    public static TokenValidationResult success(
            Claims claims,
            String username,
            List<GrantedAuthority> authorities) {
        return new TokenValidationResult(true, null, null, null, null, claims, username, authorities);
    }

    public static TokenValidationResult error(
            TokenErrorType errorType,
            String userMessage,
            String technicalDetails,
            String logLabel) {
        return new TokenValidationResult(
                false, errorType, userMessage, technicalDetails, logLabel, null, null, Collections.emptyList());
    }

    public boolean isValid() {
        return valid;
    }

    public TokenErrorType getErrorType() {
        return errorType;
    }

    public String getUserMessage() {
        return userMessage;
    }

    public String getTechnicalDetails() {
        return technicalDetails;
    }

    public Claims getClaims() {
        return claims;
    }

    public String getUsername() {
        return username;
    }

    public List<GrantedAuthority> getAuthorities() {
        return authorities;
    }
}
