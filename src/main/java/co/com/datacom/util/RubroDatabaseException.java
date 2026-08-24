package co.com.datacom.util;

public class RubroDatabaseException extends RubroBaseException {
  public RubroDatabaseException(String message, ErrorCode errorCode, Throwable cause) {
    super(message, errorCode, cause);
  }
}
