package co.com.datacom.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class IcoDTO {
	
	private Long id;
	private String organizacion;
	private String descripcion;
	private String calificacion;

}
