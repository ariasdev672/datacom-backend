package co.com.datacom.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class TipoEncuestaDTO {
	
	private Long id;
	
	private String icono;
	
    private String colorIcono;
	
    private String title;
	
    private String subTitle;
	
    private String link;

}
