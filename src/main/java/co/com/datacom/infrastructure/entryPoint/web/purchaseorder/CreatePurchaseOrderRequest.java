package co.com.datacom.infrastructure.entryPoint.web.purchaseorder;

import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplierInfoDTO;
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
public class CreatePurchaseOrderRequest {
    @NotBlank
    private String supplyOrderId;
    @NotBlank
    private String assignedToUserId;
    @NotBlank
    private String createdByUserId;

    private SupplierInfoDTO supplier; // opcional al crear
    private List<SupplyOrderDetailDTO> items; // ítems negociados (pueden diferir de la solicitud)

    private String quotationNumber;
    private String paymentTerms;
}
