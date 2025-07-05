package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import co.com.datacom.exceptions.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import co.com.datacom.dto.ComunidadDTO;
import co.com.datacom.dto.IAutoevaluacionDTO;
import co.com.datacom.dto.ITotalEncuestasPorDepartamento;
import co.com.datacom.dto.ITotalEncuestasPorModulosDTO;
import co.com.datacom.entity.Encuesta;
import co.com.datacom.entity.IcoDetalleAutoevaluacion;
import co.com.datacom.entity.IcoIndicador;
import co.com.datacom.projections.EncuestaProjection;
import co.com.datacom.repository.IEncuestaRepository;
import co.com.datacom.repository.IIcoDetalleAutoevaluacionRepository;
import co.com.datacom.repository.IIcoIndicadorRepository;
import co.com.datacom.service.IEncuestaService;

import javax.swing.text.html.Option;

@Service
public class EncuestaServiceImpl implements IEncuestaService {
	
	static final int ENCUESTA_TIPO_JAC = 4;
	static final int CALIFICACION_DEFAULT = 1;
	
	@Autowired
	private IEncuestaRepository repository;
	
	@Autowired
	private IIcoIndicadorRepository icoIndicadorRepository;
	
	@Autowired
	private IIcoDetalleAutoevaluacionRepository detalleAutoevaluacionRepository;

	@Override
	public Long guardar(Encuesta t) throws Exception {
		
		Encuesta encuestaDB = repository.save(t);
		
		return encuestaDB.getId();
	}

	@Override
	public List<Encuesta> listar() throws Exception {
		return repository.findAllByOrderByIdDesc();
	}

	@Override
	public Optional<Encuesta> listarPorId(Long id) throws Exception {
		Encuesta encuesta = repository.findById(id).orElseThrow(()-> new NotFoundException("No existe la encuesta"));
		return Optional.of(encuesta);
	}

	@Override
	public Page<EncuestaProjection> findEncuestasEnProceso(String filter, Pageable pageable) {
		return repository.findByEncuestaCerradaFalse(filter, pageable);
	}

	@Override
	public Page<EncuestaProjection> findEncuestasCerradas(String filter, Pageable pageable) {
		return repository.findByEncuestaCerradaTrue(filter, pageable);
	}

	@Override
	public Long actualizar(Encuesta e) {
		return repository.save(e).getId();
	}

	@Override
	public List<IAutoevaluacionDTO> findByTipoEncuesta(Long tipoEncuestaID) {
		return repository.findByTipoEncuesta(tipoEncuestaID);
	}

	@Override
	public List<ITotalEncuestasPorModulosDTO> totalEncuestasPorModulo() {
		return repository.totalEncuestasPorModulo();
	}

	@Override
	public List<ITotalEncuestasPorDepartamento> totalEncuestasPorDepartamento() {		
		return repository.encuestasPorDepartamento();
	}

	@Override
	public List<ComunidadDTO> listaComunidades() {
		return repository.listaComunidades();
	}

}
