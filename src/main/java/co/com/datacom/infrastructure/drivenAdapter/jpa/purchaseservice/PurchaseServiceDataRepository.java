package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseservice;

import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseservice.data.PurchaseServiceData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PurchaseServiceDataRepository extends JpaRepository<PurchaseServiceData, String> {
    List<PurchaseServiceData> findByIdQuote(String idQuote);
}
