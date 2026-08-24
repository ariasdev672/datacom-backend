package co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorpermiso;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorpermiso.data.ColaboradorPermisoAsignacionData;

public interface ColaboradorPermisoJpaRepository
        extends JpaRepository<ColaboradorPermisoAsignacionData, Long> {

    Optional<ColaboradorPermisoAsignacionData> findByColaboradorIdAndDepartamentoId(
            String colaboradorId, Long departamentoId);

    List<ColaboradorPermisoAsignacionData> findByColaboradorId(String colaboradorId);

    List<ColaboradorPermisoAsignacionData> findByDepartamentoId(Long departamentoId);
}
