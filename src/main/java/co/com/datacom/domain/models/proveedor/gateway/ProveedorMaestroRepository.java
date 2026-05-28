package co.com.datacom.domain.models.proveedor.gateway;

import co.com.datacom.domain.models.proveedor.ProveedorMaestro;
import co.com.datacom.domain.models.proveedor.enums.EstadoProveedor;
import co.com.datacom.domain.models.proveedor.enums.TipoProveedor;

import java.util.List;
import java.util.Optional;

public interface ProveedorMaestroRepository {
    ProveedorMaestro save(ProveedorMaestro proveedor);
    Optional<ProveedorMaestro> findById(String id);
    List<ProveedorMaestro> findAll();
    List<ProveedorMaestro> findByEstado(EstadoProveedor estado);
    List<ProveedorMaestro> findByTipoProveedor(TipoProveedor tipo);
    List<ProveedorMaestro> findByEstadoAndTipo(EstadoProveedor estado, TipoProveedor tipo);
    List<ProveedorMaestro> searchByNombreOrNit(String query);
    boolean existsByNit(String nit);
    boolean existsByNitAndIdNot(String nit, String id);
}
