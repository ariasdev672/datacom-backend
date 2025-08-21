package co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecordReceiptRequest {
    private String ownerUserId;
    private SatisfactionReceiptDTO receipt;
}
