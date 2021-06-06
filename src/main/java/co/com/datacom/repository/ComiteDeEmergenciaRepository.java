package co.com.datacom.repository;

import co.com.datacom.entity.ComiteEmergencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComiteDeEmergenciaRepository extends JpaRepository<ComiteEmergencia,Long> {
}
