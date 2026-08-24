package co.com.datacom.util;

public class RubroNotFoundException extends RubroBaseException {
  private final String rubroId;
  public RubroNotFoundException(String message, String rubroId) {
    super(message, ErrorCode.NOT_FOUND, null);
    this.rubroId = rubroId;
  }
  
}
