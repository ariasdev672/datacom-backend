package co.com.datacom.infrastructure.drivenAdapter.jpa.aprobador;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import co.com.datacom.infrastructure.drivenAdapter.jpa.aprobador.data.SistemaAprobadorData;

public interface SistemaAprobadorJpaRepository extends JpaRepository<SistemaAprobadorData, Long> {

    Optional<SistemaAprobadorData> findByCollaboratorId(String collaboratorId);
}
