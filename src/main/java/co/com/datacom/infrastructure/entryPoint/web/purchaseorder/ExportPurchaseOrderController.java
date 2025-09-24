package co.com.datacom.infrastructure.entryPoint.web.purchaseorder;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrderDetail;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.usecase.purchaseorder.GetPurchaseOrderByIdUseCase;
import co.com.datacom.domain.usecase.purchaseorder.GetPurchaseOrderDetailUseCase;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.SupplyOrderExcelExportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/purchase-order")
@RequiredArgsConstructor
public class ExportPurchaseOrderController {
    private final GetPurchaseOrderDetailUseCase useCase;
    private final SupplyOrderExcelExportService supplyOrderExcelExportService;

    @GetMapping(value = "/{orderId}/export-to-excel", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public ResponseEntity<byte[]> exportSupplyOrder(@PathVariable("orderId") String orderId) {
        log.info("Ingresa al controller ExportPurchaseOrderController: ");
        try {
            PurchaseOrderDetail purchaseOrderDetail = useCase.execute(orderId);
            byte[] file = supplyOrderExcelExportService.exportToExcel(purchaseOrderDetail);

            String fileName = (purchaseOrderDetail.getPurchaseOrder().getCode() != null && !purchaseOrderDetail.getPurchaseOrder().getCode().isBlank())
                    ? purchaseOrderDetail.getPurchaseOrder().getCode() + ".xls"
                    : "OCS-" + purchaseOrderDetail.getPurchaseOrder().getId() + ".xls";

            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=" + fileName)
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .body(file);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
}
