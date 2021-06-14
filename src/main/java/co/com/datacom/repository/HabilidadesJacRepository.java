package co.com.datacom.repository;

import co.com.datacom.entity.HabilidadesJac;
import co.com.datacom.entity.JuntaDirectivaJac;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HabilidadesJacRepository  extends JpaRepository<HabilidadesJac, Long> {
    List<HabilidadesJac> findAllByJac_Id(@Param("id") Long id);
}
