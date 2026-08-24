package co.com.datacom.util;

public enum ErrorCode {
  NULL_RUBRO("ERR_01"),
  NOT_FOUND("ERR_002"),
    INVALID_DATA("ERR_003"),
    DUPLICATE_KEY("ERR_004"),
    UNKNOWN_ERROR("ERR_999");

    private final String code;
    ErrorCode(String code){ this.code = code; }
    public String getCode() {
        return code;
    }
}
