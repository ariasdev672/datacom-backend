package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import co.com.datacom.dto.IAutoevaluacionDTO;
import co.com.datacom.dto.ITotalEncuestasPorDepartamento;
import co.com.datacom.dto.ITotalEncuestasPorModulosDTO;
import co.com.datacom.entity.Encuesta;
import co.com.datacom.entity.IcoDetalleAutoevaluacion;
import co.com.datacom.entity.IcoIndicador;
import co.com.datacom.repository.IEncuestaRepository;
import co.com.datacom.repository.IIcoDetalleAutoevaluacionRepository;
import co.com.datacom.repository.IIcoIndicadorRepository;
import co.com.datacom.service.IEncuestaService;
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
		
//		if(encuestaDB.getId() > 0 && encuestaDB.getTipoEncuesta().getId() == ENCUESTA_TIPO_JAC) {
//									
//			List<IcoIndicador> indicadores = icoIndicadorRepository.findAll();
//			
//			indicadores.stream().forEach(indicador -> {	
//				IcoDetalleAutoevaluacion detalle = IcoDetalleAutoevaluacion.builder()
//					.encuesta(encuestaDB)
//					.indicador(indicador)
//					.calificacion(CALIFICACION_DEFAULT)
//					.build();
//				detalleAutoevaluacionRepository.save(detalle);
//			});
//			
//		}
		
		return encuestaDB.getId();
	}

	@Override
	public List<Encuesta> listar() throws Exception {
		return repository.findAllByOrderByIdDesc();
	}

	@Override
	public Optional<Encuesta> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

	@Override
	public Page<Encuesta> findEncuestasEnProceso(Pageable pageable) {
		return repository.findByEncuestaCerradaFalse(pageable);
	}

	@Override
	public Page<Encuesta> findEncuestasCerradas(Pageable pageable) {
		return repository.findByEncuestaCerradaTrue(pageable);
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

}
