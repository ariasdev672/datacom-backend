package co.com.datacom.infrastructure.entryPoint.web.supplier.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class SupplierPageResponse {
    private List<SupplierResponse> items;
    private long totalElements;
    private int totalPages;
    private int page;
    private int size;
}
