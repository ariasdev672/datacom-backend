package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte;

import co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte.data.SolicitudTransporteAereoData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface SolicitudTransporteJpaRepository extends JpaRepository<SolicitudTransporteAereoData, UUID> {
    
    @Query("SELECT s FROM SolicitudTransporteAereoData s " +
           "WHERE (:status IS NULL OR s.status = :status) " +
           "AND (:proyecto IS NULL OR s.proyecto LIKE %:proyecto%)")
    List<SolicitudTransporteAereoData> findAllByFilters(@Param("status") String status, @Param("proyecto") String proyecto);

    boolean existsByCodigo(String codigo);
}
