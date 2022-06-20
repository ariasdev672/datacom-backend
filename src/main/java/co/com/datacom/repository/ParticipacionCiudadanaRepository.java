package co.com.datacom.repository;

import co.com.datacom.entity.ParticipacionCiudadana;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParticipacionCiudadanaRepository extends JpaRepository<ParticipacionCiudadana,Long> {
    List<ParticipacionCiudadana> findByEncuesta_Id(@Param("id") Long id);
}
