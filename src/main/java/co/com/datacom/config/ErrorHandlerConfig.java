package co.com.datacom.config;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.exceptions.InvalidRequestServiceException;
import co.com.datacom.exceptions.NotFoundException;
import co.com.datacom.util.RubroBaseException;
import co.com.datacom.util.WrapperResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class ErrorHandlerConfig extends ResponseEntityExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> allExceptions(Exception e, WebRequest request){
        e.printStackTrace();
        WrapperResponse<?> response = new WrapperResponse<>("Internal Server Error", null);
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<?> notFountException(NotFoundException e, WebRequest request){
        WrapperResponse<?> response = new WrapperResponse<>(e.getMessage(), null);
        return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
    }

    @ExceptionHandler(InvalidRequestServiceException.class)
    public ResponseEntity<?> invalidRequestServiceException(InvalidRequestServiceException e, WebRequest request){
        WrapperResponse<?> response = new WrapperResponse<>(e.getMessage(), null);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(co.com.datacom.util.BusinessException.class)
    public ResponseEntity<?> utilBusinessException(co.com.datacom.util.BusinessException e, WebRequest request) {
        java.util.Map<String, Object> errorDetails = new java.util.HashMap<>();
        errorDetails.put("code", e.getCode() != null ? e.getCode() : "BUSINESS_RULE_VIOLATION");
        errorDetails.put("message", e.getMessage());

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        body.put("error", errorDetails);

        HttpStatus status = e.getHttpStatus() != null ? e.getHttpStatus() : HttpStatus.BAD_REQUEST;
        return new ResponseEntity<>(body, status);
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<?> businessException(BusinessException e, WebRequest request) {
        java.util.Map<String, Object> errorDetails = new java.util.HashMap<>();
        errorDetails.put("code", e.getCode() != null ? e.getCode() : "BUSINESS_RULE_VIOLATION");
        errorDetails.put("message", e.getMessage());

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        body.put("error", errorDetails);

        return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RubroBaseException.class)
    public ResponseEntity<?> rubroBaseException(RubroBaseException e, WebRequest request) {
        java.util.Map<String, Object> errorDetails = new java.util.HashMap<>();
        errorDetails.put("code", e.getErrorCode() != null ? e.getErrorCode().getCode() : "RUBRO_ERROR");
        errorDetails.put("message", e.getMessage());

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        body.put("error", errorDetails);

        HttpStatus status = (e instanceof co.com.datacom.util.RubroDatabaseException)
                ? HttpStatus.CONFLICT : HttpStatus.BAD_REQUEST;
        return new ResponseEntity<>(body, status);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            org.springframework.web.bind.MethodArgumentNotValidException ex,
            org.springframework.http.HttpHeaders headers,
            org.springframework.http.HttpStatusCode status,
            WebRequest request) {
        
        java.util.List<java.util.Map<String, String>> fieldErrors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> {
                    java.util.Map<String, String> error = new java.util.HashMap<>();
                    error.put("field", err.getField());
                    error.put("message", err.getDefaultMessage());
                    return error;
                })
                .collect(java.util.stream.Collectors.toList());

        java.util.Map<String, Object> errorDetails = new java.util.HashMap<>();
        errorDetails.put("code", "VALIDATION_FAILED");
        errorDetails.put("message", "Error de validación en campos enviados.");
        errorDetails.put("fieldErrors", fieldErrors);
        
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        body.put("error", errorDetails);

        return new ResponseEntity<>(body, HttpStatus.UNPROCESSABLE_ENTITY);
    }
}
