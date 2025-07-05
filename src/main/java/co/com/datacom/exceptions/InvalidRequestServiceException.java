package co.com.datacom.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.BAD_REQUEST)
public class InvalidRequestServiceException extends RuntimeException {
    public InvalidRequestServiceException() {
    }

    public InvalidRequestServiceException(String message) {
        super(message);
    }

    public InvalidRequestServiceException(String message, Throwable cause) {
        super(message, cause);
    }

    public InvalidRequestServiceException(Throwable cause) {
        super(cause);
    }

    public InvalidRequestServiceException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
