package co.com.datacom.config.filter;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Extrae el JWT del request tolerando variaciones comunes del frontend y de Postman.
 */
public final class JwtTokenExtractor {

    private static final String[] TOKEN_HEADERS = {
            "Authorization",
            "token",
            "X-Auth-Token",
            "X-Authorization",
            "X-Access-Token"
    };

    private static final String[] PREFIXES = {"Bearer", "JWT", "Token"};

    private JwtTokenExtractor() {
    }

    public static String resolveToken(HttpServletRequest request) {
        for (String headerName : TOKEN_HEADERS) {
            String token = extractToken(request.getHeader(headerName));
            if (token != null) {
                return token;
            }
        }
        return null;
    }

    public static String extractToken(String authorizationHeader) {
        if (authorizationHeader == null || authorizationHeader.isBlank()) {
            return null;
        }

        String trimmed = stripQuotes(authorizationHeader.trim());

        for (String prefix : PREFIXES) {
            if (trimmed.regionMatches(true, 0, prefix, 0, prefix.length())) {
                String token = trimmed.substring(prefix.length()).trim();
                if (token.startsWith(":")) {
                    token = token.substring(1).trim();
                }
                token = stripQuotes(token);
                return token.isEmpty() ? null : token;
            }
        }

        if (looksLikeJwt(trimmed)) {
            return trimmed;
        }

        return null;
    }

    public static boolean hasAuthorizationHeader(String authorizationHeader) {
        return authorizationHeader != null && !authorizationHeader.isBlank();
    }

    public static boolean hasTokenCandidate(HttpServletRequest request) {
        for (String headerName : TOKEN_HEADERS) {
            if (hasAuthorizationHeader(request.getHeader(headerName))) {
                return true;
            }
        }
        return false;
    }

    private static String stripQuotes(String value) {
        if (value.length() >= 2
                && ((value.startsWith("\"") && value.endsWith("\""))
                || (value.startsWith("'") && value.endsWith("'")))) {
            return value.substring(1, value.length() - 1).trim();
        }
        return value;
    }

    private static boolean looksLikeJwt(String value) {
        String[] parts = value.split("\\.");
        return parts.length == 3 && !parts[0].isEmpty() && !parts[1].isEmpty() && !parts[2].isEmpty();
    }
}
