package co.com.datacom.config.filter;

public enum TokenErrorType {
    HEADER_MISSING("AUTH_001", "HEADER", 3),
    INVALID_PREFIX("AUTH_002", "HEADER", 3),
    TOKEN_EMPTY("AUTH_003", "HEADER", 4),
    TOKEN_BLACKLISTED("AUTH_004", "TOKEN", 7),
    INVALID_SIGNATURE("AUTH_005", "TOKEN", 8),
    EMPTY_CLAIMS("AUTH_006", "TOKEN", 6),
    NO_EXPIRATION("AUTH_007", "TOKEN", 5),
    TOKEN_EXPIRED("AUTH_008", "TOKEN", 4),
    MISSING_SUBJECT("AUTH_009", "TOKEN", 6),
    INVALID_ISSUED_AT("AUTH_010", "TOKEN", 7),
    TOKEN_NOT_YET_VALID("AUTH_011", "TOKEN", 5),
    INVALID_ISSUER("AUTH_012", "TOKEN", 7),
    INVALID_AUDIENCE("AUTH_013", "TOKEN", 7),
    MISSING_AUTHORITIES("AUTH_014", "TOKEN", 6),
    INVALID_AUTHORITIES("AUTH_015", "TOKEN", 6),
    EMPTY_AUTHORITIES("AUTH_016", "TOKEN", 5),
    VALIDATION_ERROR("AUTH_999", "TOKEN", 8);

    private final String code;
    private final String category;
    private final int severity;

    TokenErrorType(String code, String category, int severity) {
        this.code = code;
        this.category = category;
        this.severity = severity;
    }

    public String getCode() {
        return code;
    }

    public String getCategory() {
        return category;
    }

    public int getSeverity() {
        return severity;
    }
}
