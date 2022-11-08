package co.com.datacom.repository;

import co.com.datacom.entity.JuntaDirectivaJac;
import co.com.datacom.entity.ParticipacionJac;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParticipacionJacRepository  extends JpaRepository<ParticipacionJac, Long> {
    List<ParticipacionJac> findByJac_Id(@Param("id") Long id);
}
