package co.com.datacom.repository;

import co.com.datacom.entity.ContratosJac;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContratosJacRepository  extends JpaRepository<ContratosJac, Long> {
    List<ContratosJac> findByJac_Id(@Param("id") Long id);
}
