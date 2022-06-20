package co.com.datacom.converters;

import co.com.datacom.dto.IcoDTO;
import co.com.datacom.entity.IcoEvaluacion;

public class IcoConverter extends AbstractConverter<IcoEvaluacion, IcoDTO> {

	@Override
	public IcoDTO fromEntity(IcoEvaluacion entity) {
		
		return IcoDTO.builder()
				.id(entity.getId())
				.nit(entity.getJac().getNoRut())
				.organizacion(entity.getJac().getNombre())
				.localizacion("(" + entity.getJac().getComunidad().getMunicipio().getDepartamento().getNombreDepartamento()
						+", "+entity.getJac().getComunidad().getMunicipio().getNombreMunicipio()
				+") - "+entity.getJac().getComunidad().getNombreComunidad())
				.representanteLegal(entity.getJac().getRepresentanteLegal())
				.telefono(entity.getJac().getCelular())
				.descripcion(entity.getDescripcion())
				.calificacion(entity.getCalificacion())
				.usuario(entity.getUsuarioCreacion())
				.fecha(entity.getFechaCreacion())
				.build();
	}

	@Override
	public IcoEvaluacion fromDTO(IcoDTO dto) {
		// TODO Auto-generated method stub
		return null;
	}

}
