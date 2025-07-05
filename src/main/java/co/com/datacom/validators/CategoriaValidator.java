package co.com.datacom.validators;

import co.com.datacom.entity.Categoria;
import co.com.datacom.exceptions.InvalidRequestServiceException;

public class CategoriaValidator {
    public static void validate(Categoria categoria){
        if(categoria.getCodigo() == null || categoria.getCodigo().trim().isEmpty()) {
            throw new InvalidRequestServiceException("El codigo es requerido");
        }
        if(categoria.getDescripcion() == null || categoria.getDescripcion().trim().isEmpty()) {
            throw new InvalidRequestServiceException("La descripción es requerida");
        }
    }
}
