package co.com.datacom.converters;

import co.com.datacom.dto.TipoEncuestaDTO;
import co.com.datacom.entity.TipoEncuesta;

public class TipoEncuestaConverter extends AbstractConverter<TipoEncuesta, TipoEncuestaDTO> {

	@Override
	public TipoEncuestaDTO fromEntity(TipoEncuesta entity) {
		return TipoEncuestaDTO.builder()
				.id(entity.getId())
				.icono(entity.getIcono())
				.colorIcono(entity.getColorIcono())
				.title(entity.getTitle())
				.subTitle(entity.getSubTitle())
				.link(entity.getLink())
				.build();
	}

	@Override
	public TipoEncuesta fromDTO(TipoEncuestaDTO dto) {
		return TipoEncuesta.builder()
				.id(dto.getId())
				.icono(dto.getIcono())
				.colorIcono(dto.getColorIcono())
				.title(dto.getTitle())
				.subTitle(dto.getSubTitle())
				.link(dto.getLink())
				.build();
	}

}
