package co.com.datacom.infrastructure.drivenAdapter.jpa.ordencompra;

import co.com.datacom.domain.models.ordencompra.enums.OrdenStatus;
import co.com.datacom.infrastructure.drivenAdapter.jpa.ordencompra.data.OrdenCompraData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdenCompraJpaRepository extends JpaRepository<OrdenCompraData, String> {
    List<OrdenCompraData> findByStatus(OrdenStatus status);
    boolean existsByNumero(String numero);
    boolean existsByConsecutivo(String consecutivo);

    @Query("SELECT p FROM OrdenCompraData p WHERE p.proveedorMaestro.idProveedor = :proveedorId")
    List<OrdenCompraData> findByProveedorId(@Param("proveedorId") String proveedorId);

    @Query("SELECT COUNT(o) FROM OrdenCompraData o WHERE o.consecutivo LIKE CONCAT('OCS-', :year, '-%')")
    long countByConsecutivoYear(@Param("year") String year);
}
