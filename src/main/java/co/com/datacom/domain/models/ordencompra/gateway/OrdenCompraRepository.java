package co.com.datacom.domain.models.ordencompra.gateway;

import co.com.datacom.domain.models.ordencompra.OrdenCompra;
import co.com.datacom.domain.models.ordencompra.enums.OrdenStatus;

import java.util.List;
import java.util.Optional;

public interface OrdenCompraRepository {
    OrdenCompra save(OrdenCompra ordenCompra);
    Optional<OrdenCompra> findById(String id);
    List<OrdenCompra> findAll();
    List<OrdenCompra> findByStatus(OrdenStatus status);
    List<OrdenCompra> findByProveedorId(String proveedorId);
    boolean existsByNumero(String numero);
    boolean existsByConsecutivo(String consecutivo);
    void deleteById(String id);
    long countByConsecutivoYear(int year);
}
