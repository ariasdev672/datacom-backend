package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte;

import co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte.data.SolicitudTransporteTerrestreData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repositorio Spring Data JPA para Solicitudes de Transporte Terrestre.
 */
@Repository
public interface SolicitudTransporteTerrestreJpaRepository extends JpaRepository<SolicitudTransporteTerrestreData, UUID> {

    @Query("SELECT s FROM SolicitudTransporteTerrestreData s " +
           "WHERE (:status IS NULL OR s.status = :status) " +
           "AND (:proyecto IS NULL OR s.proyecto LIKE %:proyecto%)")
    List<SolicitudTransporteTerrestreData> findAllFiltered(
            @Param("status") co.com.datacom.domain.models.solicitudtransporte.enums.SolicitudStatus status, 
            @Param("proyecto") String proyecto);

    boolean existsByCodigo(String codigo);

    @Modifying
    @Query("DELETE FROM PasajeroTerrestreData p WHERE p.solicitud.idSolicitud = :id")
    void deletePasajerosBySolicitudId(@Param("id") UUID id);
}
