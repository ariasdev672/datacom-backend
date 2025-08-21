package co.com.datacom.domain.models.supplyorder;

import lombok.Builder;
import lombok.Data;

import java.util.Date;

@Data
@Builder(toBuilder = true)
public class SatisfactionReceipt {
    private final Date receivedAt;
    private final boolean accepted;
    private final Integer rating; // opcional
    private final String comments;
    private final String ownerUserId;
}
