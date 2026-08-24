package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PurchaseOrderCodeGenerator {
    private final PurchaseOrderDataRepository repository;

    public PurchaseOrderCodeGenerator(PurchaseOrderDataRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public String generateCode() {
        int currentYear = java.time.LocalDate.now().getYear();
        Long lastSequence = repository.findLastSequenceByYear(currentYear).stream().findFirst().orElse(0L);
        long nextSequence = (lastSequence != null && lastSequence > 0) ? lastSequence + 1 : 1;

        for (int attempt = 0; attempt < 100; attempt++) {
            String code = String.format("OCS-%03d-%d", nextSequence, currentYear);
            if (!repository.existsByCode(code)) {
                return code;
            }
            nextSequence++;
        }

        throw new IllegalStateException(
                "No fue posible generar un código único para la orden de compra del año " + currentYear);
    }
}
