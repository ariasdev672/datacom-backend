package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.supplyorder.ApprovalLevel;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.List;

@RequiredArgsConstructor
public class GetApprovalLevelsUseCase {
    private static final Logger log = LoggerFactory.getLogger(GetApprovalLevelsUseCase.class);

    public List<ApprovalLevel> execute() {
        log.info("Obteniendo niveles de aprobación disponibles");
        
        List<ApprovalLevel> levels = Arrays.asList(ApprovalLevel.values());
        
        log.info("Se encontraron {} niveles de aprobación", levels.size());
        return levels;
    }
} 