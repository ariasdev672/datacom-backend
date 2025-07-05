package co.com.datacom.domain.models.shared.exceptions;

public class ApplicationException extends RuntimeException{
    public enum ErrorType {
        NOT_FOUND,
        INVALID,
        ERROR
    }

    private final String title;
    private final String code;
    private final ErrorType type;

    public ApplicationException(String message) {
        this(null, message, null);
    }

    public ApplicationException(String title, String message, String code) {
        super(message);
        this.code = code;
        this.title = title;
        this.type = ErrorType.INVALID;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public ErrorType getType() {
        return type;
    }
}
