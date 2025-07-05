package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import co.com.datacom.entity.Categoria;
import co.com.datacom.entity.Parametro;
import co.com.datacom.projections.IcoEvaluacionProjection;
import co.com.datacom.repository.ParametroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.IcoEvaluacion;
import co.com.datacom.repository.IIcoEvaluacionRepository;
import co.com.datacom.service.IIcoEvaluacionService;

@Service
public class IcoEvaluacionServiceImpl implements IIcoEvaluacionService {
	private final static String CATEGORIA_TIPO_ESTUDIO = "4";
	
	@Autowired
	private IIcoEvaluacionRepository repository;
	@Autowired
	private ParametroRepository parametroRepository;

	@Override
	public Long guardar(IcoEvaluacion t) throws Exception {
		Parametro parametro = parametroRepository.findFirstByCategoriaAndEstadoOrderByIdAsc(CATEGORIA_TIPO_ESTUDIO);
		if(parametro == null){
			throw new RuntimeException("No se encontró un tipo de estudio activo");
		}
		t.setTipoEstudio(parametro);
		return repository.save(t).getId();
	}

	@Override
	public List<IcoEvaluacion> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<IcoEvaluacion> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

	@Override
	public List<IcoEvaluacion> listarPorJacId(long jacID) {
		return repository.listarPorJacId(jacID);
	}

	@Override
	public Page<IcoEvaluacionProjection> listarIcos(String filter, Pageable pageable) {
		return repository.listarIcos(filter, pageable);
	}

}
