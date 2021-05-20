package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.InformacionGeneral;

@Repository
public interface InformacionGeneralRepository extends JpaRepository<InformacionGeneral, Long> {
	
}
