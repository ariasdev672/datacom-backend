package co.com.datacom.converters;

import co.com.datacom.dto.IcoDTO;
import co.com.datacom.entity.IcoEvaluacion;

public class IcoConverter extends AbstractConverter<IcoEvaluacion, IcoDTO> {

	@Override
	public IcoDTO fromEntity(IcoEvaluacion entity) {
		
		return IcoDTO.builder()
				.id(entity.getId())
				.organizacion(entity.getJac().getNombre())
				.calificacion(entity.getCalificacion())
				.descripcion(entity.getDescripcion())
				.build();
	}

	@Override
	public IcoEvaluacion fromDTO(IcoDTO dto) {
		// TODO Auto-generated method stub
		return null;
	}

}
