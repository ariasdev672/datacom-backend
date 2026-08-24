package co.com.datacom.util;

public class RubroBusinessException extends RubroBaseException{
  public RubroBusinessException(String message, ErrorCode errorCode, Throwable cause) {
    super(message, errorCode, cause);
  }
  
}
