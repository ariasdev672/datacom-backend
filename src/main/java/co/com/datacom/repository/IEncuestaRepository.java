package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Encuesta;

@Repository
public interface IEncuestaRepository extends JpaRepository<Encuesta, Long> {
	
	List<Encuesta> findAllByOrderByIdDesc();
	
	List<Encuesta> findByEncuestaCerradaFalse();
	
	List<Encuesta> findByEncuestaCerradaTrue();

}
