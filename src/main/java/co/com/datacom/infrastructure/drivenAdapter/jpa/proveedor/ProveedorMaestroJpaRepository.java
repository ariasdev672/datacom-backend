package co.com.datacom.infrastructure.drivenAdapter.jpa.proveedor;

import co.com.datacom.domain.models.proveedor.enums.EstadoProveedor;
import co.com.datacom.domain.models.proveedor.enums.TipoProveedor;
import co.com.datacom.infrastructure.drivenAdapter.jpa.proveedor.data.ProveedorMaestroData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProveedorMaestroJpaRepository extends JpaRepository<ProveedorMaestroData, String> {

    List<ProveedorMaestroData> findByEstado(EstadoProveedor estado);

    List<ProveedorMaestroData> findByTipoProveedor(TipoProveedor tipo);

    List<ProveedorMaestroData> findByEstadoAndTipoProveedor(EstadoProveedor estado, TipoProveedor tipo);

    @Query("SELECT p FROM ProveedorMaestroData p WHERE " +
           "LOWER(p.nombreRazonSocial) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(p.nit) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<ProveedorMaestroData> searchByNombreOrNit(@Param("query") String query);

    boolean existsByNit(String nit);

    boolean existsByNitAndIdProveedorNot(String nit, String idProveedor);
}
