package co.com.datacom.validators;

import co.com.datacom.entity.Encuesta;

public class EncuestaValidator {
	
	public static void validate(Encuesta encuesta) {
		
		if(encuesta.getAnio() == null || encuesta.getAnio().trim().isEmpty()) {
			throw new RuntimeException("El año es requerido");
		}
		
	}

}
