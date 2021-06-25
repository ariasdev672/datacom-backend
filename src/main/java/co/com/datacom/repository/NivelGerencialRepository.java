package co.com.datacom.repository;

import co.com.datacom.entity.NivelGerencial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NivelGerencialRepository extends JpaRepository<NivelGerencial, Long> {
}
