package co.com.datacom.domain.models.purchaseservice.gateway;

import co.com.datacom.domain.models.purchaseservice.PurchaseService;

import java.util.List;
import java.util.Optional;

public interface PurchaseServiceRepository {
    PurchaseService save(PurchaseService purchaseService);
    Optional<PurchaseService> findById(String id);
    List<PurchaseService> findByIdQuote(String idQuote);
    List<PurchaseService> findAll();
    void deleteById(String id);
}
