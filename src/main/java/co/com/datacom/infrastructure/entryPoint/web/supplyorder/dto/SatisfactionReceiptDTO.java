package co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SatisfactionReceiptDTO {
    private Date receivedAt;
    private boolean accepted;
    private Integer rating;
    private String comments;
    private String ownerUserId;
}
