package co.com.datacom.repository;

import co.com.datacom.entity.ParticipacionCiudadana;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParticipacionCiudadanaRepository extends JpaRepository<ParticipacionCiudadana,Long> {
}
