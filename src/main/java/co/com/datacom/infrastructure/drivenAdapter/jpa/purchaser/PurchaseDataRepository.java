package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaser;

import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaser.data.PurchaseData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseDataRepository extends JpaRepository<PurchaseData, String> {
}
