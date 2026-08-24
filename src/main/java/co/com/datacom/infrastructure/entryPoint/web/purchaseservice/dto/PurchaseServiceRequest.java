package co.com.datacom.infrastructure.entryPoint.web.purchaseservice.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseServiceRequest {
    private String id;

    @JsonAlias("id_quote")
    private String idQuote;

    @NotEmpty(message = "Debe indicar al menos un comprador (id_purchasers)")
    private List<@NotBlank String> purchaserIds;

    @NotEmpty(message = "Debe indicar al menos un proveedor (id_proveedors)")
    private List<@NotBlank String> supplierIds;

    @Valid
    @NotEmpty(message = "Debe indicar al menos un producto")
    private List<PurchaseServiceProductRequest> products;

    @Data
    @Builder(toBuilder = true)
    @AllArgsConstructor
    @NoArgsConstructor
    public static class PurchaseServiceProductRequest {
        private String id;

        @NotBlank(message = "El nombre del producto es requerido")
        private String productName;

        private int quantity;
        private Double unitPrice;
    }
}
