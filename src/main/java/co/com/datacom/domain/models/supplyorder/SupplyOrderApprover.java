package co.com.datacom.domain.models.supplyorder;

import lombok.Builder;
import lombok.Data;

import java.util.Date;

@Data
@Builder(toBuilder = true)
public class SupplyOrderApprover {
    private final String id;
    private final String userId;
    private final String email;
    private final String userPosition;
    private final boolean approved;
    private final Date approvalDate;
    private final String rejectionReason;
}
