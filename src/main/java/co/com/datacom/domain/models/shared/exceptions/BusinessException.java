package co.com.datacom.domain.models.shared.exceptions;

import lombok.Getter;

import java.util.function.Supplier;

public class BusinessException extends ApplicationException{

    private static final String FIELD_REQUIRED = "field.required";

    @Getter
    public enum Type {
        INVALID_SOLICITUD_INITIAL_DATA("", "Los datos para crear la solicitud no son válidos", ""),
        INVALID_DETALLE_LIST("", "El detalle no puede ser vacío", ""),
        INVALID_APROBADORES_LIST("", "Se requieren aprobadores", ""),
        SOLICITUD_NOT_FOUND("", "La solicitud indicada no existe!", ""),
        INVALID_AMOUNT_OR_DELIVERY_DATE("", "No hay fondos suficientes o está fuera del período de los proyectos relacionados!", ""),
        INVALID_JAC_DATA(FIELD_REQUIRED, "Los datos de la Jac son obligatorios!", "JAC_INVALID_FIELD"),
        ;

        private final String title;
        private final String message;
        private final String code;
        private final ErrorType type;

        public BusinessException build() {
            return new BusinessException(this);
        }

        public Supplier<Throwable> defer() {
            return () -> new BusinessException(this);
        }

        Type(String title, String message, String code) {
            this.title = title;
            this.message = message;
            this.code = code;
            this.type = ErrorType.INVALID;
        }

        Type(String title, String message, String code, ErrorType errorType) {
            this.title = title;
            this.message = message;
            this.code = code;
            this.type = errorType;
        }
    }
    private final Type type;
    public BusinessException(Type type) {
        super(type.title, type.message, type.code);
        this.type = type;
    }


}
