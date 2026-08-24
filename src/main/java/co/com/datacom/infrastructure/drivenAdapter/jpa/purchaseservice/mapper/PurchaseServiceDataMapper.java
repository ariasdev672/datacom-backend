package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseservice.mapper;

import co.com.datacom.domain.models.purchaseservice.PurchaseService;
import co.com.datacom.domain.models.purchaseservice.PurchaseServiceProduct;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseservice.data.PurchaseServiceData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseservice.data.PurchaseServiceProductData;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class PurchaseServiceDataMapper {

    public static PurchaseServiceData toData(PurchaseService domain) {
        if (domain == null) return null;

        List<PurchaseServiceProductData> products = new ArrayList<>();
        if (domain.getProducts() != null) {
            for (PurchaseServiceProduct product : domain.getProducts()) {
                PurchaseServiceProductData productData = PurchaseServiceProductData.builder()
                        .id(product.getId())
                        .productName(product.getProductName())
                        .quantity(product.getQuantity())
                        .unitPrice(product.getUnitPrice())
                        .build();
                productData.setPurchaseServiceData(null);
                products.add(productData);
            }
        }

        return PurchaseServiceData.builder()
                .id(domain.getId())
                .idQuote(domain.getIdQuote())
                .purchaserIds(domain.getPurchaserIds() == null ? new ArrayList<>() : new ArrayList<>(domain.getPurchaserIds()))
                .supplierIds(domain.getSupplierIds() == null ? new ArrayList<>() : new ArrayList<>(domain.getSupplierIds()))
                .products(products)
                .updatedAt(domain.getUpdatedAt())
                .build();
    }

    public static void linkProducts(PurchaseServiceData parent) {
        if (parent.getProducts() != null) {
            parent.getProducts().forEach(product -> {
                if (product.getId() == null || product.getId().isBlank()) {
                    product.setId(java.util.UUID.randomUUID().toString());
                }
                product.setPurchaseServiceData(parent);
            });
        }
    }

    public static PurchaseService toDomain(PurchaseServiceData data) {
        if (data == null) return null;

        List<PurchaseServiceProduct> products = data.getProducts() == null ? List.of()
                : data.getProducts().stream()
                        .map(PurchaseServiceDataMapper::toProductDomain)
                        .toList();

        return PurchaseService.builder()
                .id(data.getId())
                .idQuote(data.getIdQuote())
                .purchaserIds(data.getPurchaserIds() == null ? List.of() : List.copyOf(data.getPurchaserIds()))
                .supplierIds(data.getSupplierIds() == null ? List.of() : List.copyOf(data.getSupplierIds()))
                .products(products)
                .createdAt(parseCreatedAt(data.getCreatedAt()))
                .updatedAt(data.getUpdatedAt())
                .build();
    }

    private static Date parseCreatedAt(String createdAt) {
        if (createdAt == null || createdAt.isBlank()) return null;
        try {
            return Date.from(LocalDate.parse(createdAt).atStartOfDay(ZoneId.systemDefault()).toInstant());
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public static PurchaseServiceProduct toProductDomain(PurchaseServiceProductData data) {
        if (data == null) return null;
        return PurchaseServiceProduct.builder()
                .id(data.getId())
                .productName(data.getProductName())
                .quantity(data.getQuantity())
                .unitPrice(data.getUnitPrice())
                .build();
    }
}
