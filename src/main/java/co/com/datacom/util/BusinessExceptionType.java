package co.com.datacom.util;

import org.springframework.http.HttpStatus;

import lombok.Getter;
import lombok.RequiredArgsConstructor;


@Getter
@RequiredArgsConstructor
public enum BusinessExceptionType {
    RESOURCE_NOT_FOUND("PLAN-001", "Recurso no encontrado", HttpStatus.NOT_FOUND),
    INVALID_STATUS_TRANSITION("PLAN-002", "Transición de estado inválida", HttpStatus.BAD_REQUEST),
    INVALID_AMOUNT_OR_DELIVERY_DATE("PLAN-003", "Cantidad o fecha de entrega inválida", HttpStatus.BAD_REQUEST),
    INVALID_STATE("PLAN-004", "Estado inválido para la operación", HttpStatus.CONFLICT),
    DATABASE_ERROR("PLAN-005", "Error de base de datos", HttpStatus.INTERNAL_SERVER_ERROR),
    INTERNAL_ERROR("PLAN-006", "Error interno del servidor", HttpStatus.INTERNAL_SERVER_ERROR),
    INVALID_PARAMETER("PLAN-007", "Parámetro inválido", HttpStatus.BAD_REQUEST);
    
    private final String code;
    private final String message;
    private final HttpStatus httpStatus;
    
    public BusinessException build() {
        return new BusinessException(this, message);
    }
    
    public BusinessException build(String customMessage) {
        return new BusinessException(this, customMessage);
    }
}
