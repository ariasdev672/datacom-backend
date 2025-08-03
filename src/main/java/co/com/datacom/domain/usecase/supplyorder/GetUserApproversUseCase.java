package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.supplyorder.ApprovalLevel;
import co.com.datacom.infrastructure.drivenAdapter.jpa.users.UserApproverDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.users.data.UserApproverData;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

@RequiredArgsConstructor
public class GetUserApproversUseCase {
    private static final Logger log = LoggerFactory.getLogger(GetUserApproversUseCase.class);
    
    private final UserApproverDataRepository userApproverRepository;

    public ApprovalConfigResult execute(String userId, ApprovalLevel approvalLevel) {
        log.info("Obteniendo aprobadores para usuario: {} y nivel: {}", userId, approvalLevel);
        
        // Buscar aprobador para VoBo usando el rol del enum
        Optional<UserApproverData> voBoApprover = userApproverRepository
                .findByUserIdAndRole(userId, approvalLevel.getVoBoRole());
        
        // Buscar aprobador para decisión usando el rol del enum        
        Optional<UserApproverData> decisionApprover = userApproverRepository
                .findByUserIdAndRole(userId, approvalLevel.getDecisionRole());
        
        log.info("VoBo aprobador encontrado: {}, Decisión aprobador encontrado: {}", 
                voBoApprover.isPresent(), decisionApprover.isPresent());
        
        return ApprovalConfigResult.builder()
                .approvalLevel(approvalLevel)
                .voBoApprover(voBoApprover.orElse(null))
                .decisionApprover(decisionApprover.orElse(null))
                .build();
    }
    
    // Clase interna para encapsular el resultado
    @lombok.Builder
    @lombok.Data
    public static class ApprovalConfigResult {
        private final ApprovalLevel approvalLevel;
        private final UserApproverData voBoApprover;
        private final UserApproverData decisionApprover;
    }
} 