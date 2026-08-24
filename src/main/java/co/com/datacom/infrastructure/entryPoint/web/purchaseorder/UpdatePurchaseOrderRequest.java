package co.com.datacom.infrastructure.entryPoint.web.purchaseorder;

import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderDetailDTO;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class UpdatePurchaseOrderRequest {
    @NotBlank
    private String assignedToUserId;

    private String supplierId;
    private String status;
    private String quotationNumber;
    private String paymentTerms;
    private String agreedDeliveryDate;
    private List<SupplyOrderDetailDTO> items;
}
