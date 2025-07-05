package co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class SupplyOrderApproverDTO {
    private String id;
    private String userId;
    private String email;
    private String userPosition;
    private boolean approved;
    private Date approvalDate;
    private String rejectionReason;
}
