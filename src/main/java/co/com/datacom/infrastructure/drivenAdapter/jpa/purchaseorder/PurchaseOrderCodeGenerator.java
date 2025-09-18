package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PurchaseOrderCodeGenerator {
    private final PurchaseOrderDataRepository repository;

    public PurchaseOrderCodeGenerator(PurchaseOrderDataRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public String generateCode() {
        int currentYear = java.time.LocalDate.now().getYear();
        Long lastSequence = repository.findLastSequenceByYear(currentYear).stream().findFirst().orElse(0L);
        long nextSequence = (lastSequence != null) ? lastSequence + 1 : 1;
        return String.format("OCS-%03d-%d", nextSequence, currentYear);
    }
}
