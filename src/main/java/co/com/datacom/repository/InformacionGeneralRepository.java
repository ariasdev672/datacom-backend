package co.com.datacom.repository;

import co.com.datacom.entity.InformacionGeneral;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InformacionGeneralRepository extends JpaRepository<InformacionGeneral, Long> {

}
