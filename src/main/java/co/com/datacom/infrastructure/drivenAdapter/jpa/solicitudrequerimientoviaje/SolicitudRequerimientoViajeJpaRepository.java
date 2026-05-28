package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudrequerimientoviaje;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudrequerimientoviaje.data.SolicitudRequerimientoViajeData;

public interface SolicitudRequerimientoViajeJpaRepository extends JpaRepository<SolicitudRequerimientoViajeData, Long> {

    List<SolicitudRequerimientoViajeData> findAllByOrderByCreatedAtDesc();
}
