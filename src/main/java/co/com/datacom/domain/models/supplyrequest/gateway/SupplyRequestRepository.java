package co.com.datacom.domain.models.supplyrequest.gateway;

import co.com.datacom.domain.models.supplyrequest.SupplyRequest;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de Infraestructura / Gateway para la Solicitud de Abastecimiento.
 * Sigue el principio de Inversión de Dependencias (D de SOLID)
 */
public interface SupplyRequestRepository {

    /**
     * Persistir la solicitud y sus entidades conectadas
     */
    SupplyRequest save(SupplyRequest supplyRequest);

    /**
     * Consultar solicitud por su identificador
     */
    Optional<SupplyRequest> findById(String id);

    /**
     * Consultar el listado histórico de todas las solicitudes
     */
    List<SupplyRequest> findAll();

    /**
     * Eliminar una solicitud por su identificador
     */
    void deleteById(String id);
}
