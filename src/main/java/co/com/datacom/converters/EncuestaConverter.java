package co.com.datacom.converters;

import co.com.datacom.dto.EncuestaDTO;
import co.com.datacom.entity.Encuesta;

public class EncuestaConverter extends AbstractConverter<Encuesta, EncuestaDTO> {

	@Override
	public EncuestaDTO fromEntity(Encuesta entity) {
		return EncuestaDTO.builder()
				.id(entity.getId())
				.tipoEncuesta(entity.getTipoEncuesta().getTitle())
				.tipoEstudio(entity.getTipoEstudio().getNombre())
				.fecha(entity.getAnio()+"-"+entity.getMes()+"-"+entity.getDia())
				.build();
	}

	@Override
	public Encuesta fromDTO(EncuestaDTO dto) {
		// TODO Auto-generated method stub
		return null;
	}

}
