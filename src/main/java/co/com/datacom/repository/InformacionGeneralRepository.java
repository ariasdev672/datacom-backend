package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Encuesta;
import co.com.datacom.entity.InformacionGeneral;

@Repository
public interface InformacionGeneralRepository extends JpaRepository<InformacionGeneral, Long> {
	
	//List<InformacionGeneral> findByEncuesta(Long encuesta);
	
}
