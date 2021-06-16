package co.com.datacom.repository;

import co.com.datacom.entity.JuntaDirectivaJac;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JuntaDirectivaJacRepository extends JpaRepository<JuntaDirectivaJac, Long> {

    List<JuntaDirectivaJac> findByJac_Id(@Param("id") Long id);
}
