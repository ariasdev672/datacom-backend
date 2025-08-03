package co.com.datacom.infrastructure.entryPoint.web.config.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class ApprovalConfigResponseDTO {
    private ApprovalLevelConfigDTO approvalLevel;
    private UserApproverDTO voBoApprover;      // Usuario específico con rol VoBo
    private UserApproverDTO decisionApprover;  // Usuario específico con rol decisión
} 