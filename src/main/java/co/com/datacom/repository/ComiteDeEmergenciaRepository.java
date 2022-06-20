package co.com.datacom.repository;

import co.com.datacom.entity.ComiteEmergencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComiteDeEmergenciaRepository extends JpaRepository<ComiteEmergencia,Long> {
    List<ComiteEmergencia> findByEncuesta_Id(@Param("id") Long id);
}
