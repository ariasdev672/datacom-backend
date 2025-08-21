package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder;

import java.time.LocalDate;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;



@Service
public class SupplyOrderCodeGenerator {
    private final SupplyOrderDataRepository repository;
    
    public SupplyOrderCodeGenerator(SupplyOrderDataRepository repository) {
        this.repository = repository;
    }
    
    @Transactional
    public String generateCode() {
        int currentYear = LocalDate.now().getYear();
        
        // Obtener el último número secuencial del año actual
        Long lastSequence = repository.findLastSequenceByYear(currentYear)
        .stream()
        .findFirst()
        .orElse(0L);
        
        // Incrementar el secuencial
        long nextSequence = (lastSequence != null) ? lastSequence + 1 : 1;
        
        // Formatear el código: OCS-001-2025
        return String.format("OCS-%03d-%d", nextSequence, currentYear);
    }
    
}
