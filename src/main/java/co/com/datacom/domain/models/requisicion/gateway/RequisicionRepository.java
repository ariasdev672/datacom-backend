package co.com.datacom.domain.models.requisicion.gateway;

import co.com.datacom.domain.models.requisicion.Requisicion;
import co.com.datacom.domain.models.requisicion.RequisicionItem;
import co.com.datacom.domain.models.requisicion.RequisicionStatus;

import java.util.List;
import java.util.Optional;

/**
 * Port (gateway) that defines the persistence contract for Requisicion.
 * Follows Hexagonal Architecture — Dependency Inversion.
 */
public interface RequisicionRepository {
    Requisicion save(Requisicion requisicion);
    Optional<Requisicion> findById(String id);
    List<Requisicion> findAll();
    List<Requisicion> findAllByStatus(RequisicionStatus status);
    Requisicion updateItems(String id, List<RequisicionItem> items);
    Requisicion updateStatus(String id, RequisicionStatus status);
    void deleteById(String id);
}
