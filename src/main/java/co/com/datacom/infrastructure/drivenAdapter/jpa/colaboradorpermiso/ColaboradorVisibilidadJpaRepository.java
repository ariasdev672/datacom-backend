package co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorpermiso;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorpermiso.data.ColaboradorVisibilidadData;

public interface ColaboradorVisibilidadJpaRepository
        extends JpaRepository<ColaboradorVisibilidadData, Long> {

    Optional<ColaboradorVisibilidadData> findByColaboradorId(String colaboradorId);

    Optional<ColaboradorVisibilidadData> findByUsuarioId(String usuarioId);
}
