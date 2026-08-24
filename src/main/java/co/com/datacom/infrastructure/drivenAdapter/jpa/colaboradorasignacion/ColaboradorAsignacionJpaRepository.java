package co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorasignacion;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorasignacion.data.ColaboradorAsignacionData;

public interface ColaboradorAsignacionJpaRepository
        extends JpaRepository<ColaboradorAsignacionData, Long> {

    Optional<ColaboradorAsignacionData> findByColaboradorIdAndDepartamentoId(
            String colaboradorId, Long departamentoId);

    List<ColaboradorAsignacionData> findByColaboradorId(String colaboradorId);

    List<ColaboradorAsignacionData> findByDepartamentoId(Long departamentoId);

    void deleteByColaboradorId(String colaboradorId);
}
