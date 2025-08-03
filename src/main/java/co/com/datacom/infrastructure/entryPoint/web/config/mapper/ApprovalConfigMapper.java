package co.com.datacom.infrastructure.entryPoint.web.config.mapper;

import co.com.datacom.domain.models.supplyorder.ApprovalLevel;
import co.com.datacom.domain.usecase.supplyorder.GetUserApproversUseCase;
import co.com.datacom.infrastructure.drivenAdapter.jpa.users.data.UserApproverData;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ApprovalConfigResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ApprovalLevelConfigDTO;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.UserApproverDTO;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ApprovalConfigMapper {

    /**
     * Convierte ApprovalLevel enum a ApprovalLevelConfigDTO
     */
    public static ApprovalLevelConfigDTO toApprovalLevelConfigDTO(ApprovalLevel approvalLevel) {
        if (approvalLevel == null) {
            return null;
        }
        
        return ApprovalLevelConfigDTO.builder()
                .code(approvalLevel.name())
                .description(approvalLevel.getDescription())
                .minAmount(approvalLevel.getMinAmount())
                .maxAmount(approvalLevel.getMaxAmount())
                .voBoRole(approvalLevel.getVoBoRole())
                .decisionRole(approvalLevel.getDecisionRole())
                .build();
    }

    /**
     * Convierte UserApproverData a UserApproverDTO
     */
    public static UserApproverDTO toUserApproverDTO(UserApproverData userApproverData) {
        if (userApproverData == null) {
            return null;
        }
        
        return UserApproverDTO.builder()
                .userId(userApproverData.getApproverUserId())
                .name(userApproverData.getApproverName())
                .email(userApproverData.getApproverEmail())
                .role(userApproverData.getApproverRole())
                .build();
    }

    /**
     * Convierte ApprovalConfigResult a ApprovalConfigResponseDTO
     */
    public static ApprovalConfigResponseDTO toApprovalConfigResponseDTO(
            GetUserApproversUseCase.ApprovalConfigResult result) {
        
        if (result == null) {
            return null;
        }
        
        return ApprovalConfigResponseDTO.builder()
                .approvalLevel(toApprovalLevelConfigDTO(result.getApprovalLevel()))
                .voBoApprover(toUserApproverDTO(result.getVoBoApprover()))
                .decisionApprover(toUserApproverDTO(result.getDecisionApprover()))
                .build();
    }
} 