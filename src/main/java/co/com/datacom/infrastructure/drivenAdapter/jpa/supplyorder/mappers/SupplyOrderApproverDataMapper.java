package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.mappers;

import co.com.datacom.domain.models.supplyorder.SupplyOrderApprover;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyOrderApproverData;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyOrderApproverDataMapper {
    public static SupplyOrderApproverData toData(SupplyOrderApprover supplyOrderApprover){
        if(supplyOrderApprover == null){
            return null;
        }
        return SupplyOrderApproverData.builder()
                .id(supplyOrderApprover.getId())
                .userId(supplyOrderApprover.getUserId())
                .email(supplyOrderApprover.getEmail())
                .userPosition(supplyOrderApprover.getUserPosition())
                .approved(supplyOrderApprover.isApproved())
                .approvalDate(supplyOrderApprover.getApprovalDate())
                .rejectionReason(supplyOrderApprover.getRejectionReason())
                .build();
    }

    public static SupplyOrderApprover toEntity(SupplyOrderApproverData supplyOrderApproverData){
        if(supplyOrderApproverData == null){
            return null;
        }
        return SupplyOrderApprover.builder()
                .id(supplyOrderApproverData.getId())
                .userId(supplyOrderApproverData.getUserId())
                .email(supplyOrderApproverData.getEmail())
                .userPosition(supplyOrderApproverData.getUserPosition())
                .approved(supplyOrderApproverData.isApproved())
                .approvalDate(supplyOrderApproverData.getApprovalDate())
                .rejectionReason(supplyOrderApproverData.getRejectionReason())
                .build();
    }
}
