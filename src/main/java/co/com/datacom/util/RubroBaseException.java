package co.com.datacom.util;

public class RubroBaseException extends RuntimeException {
  private final ErrorCode errorCode;

  protected RubroBaseException(String message, ErrorCode errorCode, Throwable cause){
    super(message, cause);
    this.errorCode = errorCode;
  }

  public ErrorCode getErrorCode() {
    return errorCode;
  }
  
}
