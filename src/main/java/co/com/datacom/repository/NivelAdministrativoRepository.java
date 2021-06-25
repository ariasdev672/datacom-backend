package co.com.datacom.repository;

import co.com.datacom.entity.NivelAdministrativo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NivelAdministrativoRepository extends JpaRepository<NivelAdministrativo,Long> {
}
