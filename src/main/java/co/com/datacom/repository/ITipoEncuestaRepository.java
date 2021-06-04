package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.TipoEncuesta;

@Repository
public interface ITipoEncuestaRepository extends JpaRepository<TipoEncuesta, Long> {
	
	List<TipoEncuesta> findAllByOrderByIdDesc();

}
