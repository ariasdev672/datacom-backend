package co.com.datacom.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class EncuestaDTO {
	
	private Long id;
	private String tipoEncuesta;
	private String tipoEstudio;
	private String fecha;
	private String usuario;

}
