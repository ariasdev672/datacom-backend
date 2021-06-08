package co.com.datacom.repository;

import co.com.datacom.entity.IntegrantesComiteEmergencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IIntegranteComiteEmergenciaRepository extends JpaRepository<IntegrantesComiteEmergencia, Long> {
    List<IntegrantesComiteEmergencia> findByComiteEmergencia_Id(@Param("id") Long id);
}
