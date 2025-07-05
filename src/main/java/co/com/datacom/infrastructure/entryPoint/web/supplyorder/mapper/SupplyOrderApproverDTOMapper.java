package co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper;

import co.com.datacom.domain.models.supplyorder.SupplyOrderApprover;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderApproverDTO;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyOrderApproverDTOMapper {
    public static SupplyOrderApprover toEntity(SupplyOrderApproverDTO dto){
        if(dto == null){
            return null;
        }
        return SupplyOrderApprover.builder()
                .id(dto.getId())
                .userId(dto.getUserId())
                .email(dto.getEmail())
                .userPosition(dto.getUserPosition())
                .approved(dto.isApproved())
                .approvalDate(dto.getApprovalDate())
                .rejectionReason(dto.getRejectionReason())
                .build();
    }

    public static SupplyOrderApproverDTO toDTO(SupplyOrderApprover approver){
        if(approver == null){
            return null;
        }
        return SupplyOrderApproverDTO.builder()
                .id(approver.getId())
                .userId(approver.getUserId())
                .email(approver.getEmail())
                .userPosition(approver.getUserPosition())
                .approved(approver.isApproved())
                .approvalDate(approver.getApprovalDate())
                .rejectionReason(approver.getRejectionReason())
                .build();
    }

    public static List<SupplyOrderApproverDTO> toDTOList(List<SupplyOrderApprover> approvers){
        if(approvers == null){
            return null;
        }
        return approvers.stream()
                .map(SupplyOrderApproverDTOMapper::toDTO)
                .collect(Collectors.toList());
    }
}
