package co.com.datacom.util;

import lombok.Getter;
import org.springframework.http.HttpStatus;


@Getter
public class BusinessException extends RuntimeException {
    
    private final BusinessExceptionType type;
    private final String code;
    private final HttpStatus httpStatus;
    

    public BusinessException(BusinessExceptionType type, String message) {
        super(message);
        this.type = type;
        this.code = type.getCode();
        this.httpStatus = type.getHttpStatus();
    }
}
