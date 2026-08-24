package co.com.datacom.infrastructure.entryPoint.web.purchaseservice.mapper;

import co.com.datacom.domain.models.purchaseservice.PurchaseService;
import co.com.datacom.domain.models.purchaseservice.PurchaseServiceProduct;
import co.com.datacom.infrastructure.entryPoint.web.purchaseservice.dto.PurchaseServiceRequest;
import co.com.datacom.infrastructure.entryPoint.web.purchaseservice.dto.PurchaseServiceResponse;

import java.math.BigDecimal;
import java.util.List;

public class PurchaseServiceDTOMapper {

    public static PurchaseService toDomain(PurchaseServiceRequest request) {
        if (request == null) return null;

        List<PurchaseServiceProduct> products = request.getProducts() == null ? List.of()
                : request.getProducts().stream()
                        .map(PurchaseServiceDTOMapper::toProductDomain)
                        .toList();

        return PurchaseService.builder()
                .id(request.getId())
                .idQuote(request.getIdQuote())
                .purchaserIds(request.getPurchaserIds())
                .supplierIds(request.getSupplierIds())
                .products(products)
                .build();
    }

    public static PurchaseServiceProduct toProductDomain(PurchaseServiceRequest.PurchaseServiceProductRequest product) {
        if (product == null) return null;
        return PurchaseServiceProduct.builder()
                .id(product.getId())
                .productName(product.getProductName())
                .quantity(product.getQuantity())
                .unitPrice(product.getUnitPrice() == null ? BigDecimal.ZERO : BigDecimal.valueOf(product.getUnitPrice()))
                .build();
    }

    public static PurchaseServiceResponse toResponse(PurchaseService purchaseService) {
        if (purchaseService == null) return null;

        List<PurchaseServiceResponse.PurchaseServiceProductResponse> products = purchaseService.getProducts() == null
                ? List.of()
                : purchaseService.getProducts().stream()
                        .map(PurchaseServiceDTOMapper::toProductResponse)
                        .toList();

        return PurchaseServiceResponse.builder()
                .id(purchaseService.getId())
                .idQuote(purchaseService.getIdQuote())
                .purchaserIds(purchaseService.getPurchaserIds())
                .supplierIds(purchaseService.getSupplierIds())
                .products(products)
                .createdAt(purchaseService.getCreatedAt())
                .updatedAt(purchaseService.getUpdatedAt())
                .total(purchaseService.calculateTotal())
                .build();
    }

    public static PurchaseServiceResponse.PurchaseServiceProductResponse toProductResponse(PurchaseServiceProduct product) {
        if (product == null) return null;
        return PurchaseServiceResponse.PurchaseServiceProductResponse.builder()
                .id(product.getId())
                .productName(product.getProductName())
                .quantity(product.getQuantity())
                .unitPrice(product.getUnitPrice())
                .total(product.total())
                .build();
    }
}
