package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.mappers;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.data.PurchaseOrderData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.data.PurchaseOrderItemData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplierData;

import java.util.Calendar;
import java.util.List;
import java.util.stream.Collectors;

public class PurchaseOrderDataMapper {

    public static PurchaseOrderData toData(PurchaseOrder order) {
        PurchaseOrderData data = PurchaseOrderData.builder()
                .id(order.getId())
                .active(true)
                .code(order.getCode())
                .supplyOrderId(order.getSupplyOrderId())
                .status(order.getStatus())
                .createdAtTs(dateToCalendar(order.getCreatedAt()))
                .assignedToUserId(order.getAssignedToUserId())
                .supplier(order.getSupplier() == null ? null
                        : SupplierData.builder()
                                .supplierId(order.getSupplier().getSupplierId())
                                .name(order.getSupplier().getName())
                                .nit(order.getSupplier().getNit())
                                .contactName(order.getSupplier().getContactName())
                                .email(order.getSupplier().getEmail())
                                .phone(order.getSupplier().getPhone())
                                .address(order.getSupplier().getAddress())
                                .build())
                .quotationNumber(order.getQuotationNumber())
                .paymentTerms(order.getPaymentTerms())
                .agreedDeliveryDate(dateToCalendar(order.getAgreedDeliveryDate()))
                .rejectionInfo(order.getRejectionInfo())
                .build();

        if (order.getItems() != null) {
            List<PurchaseOrderItemData> itemData = order.getItems().stream().map(item -> PurchaseOrderItemData.builder()
                    .id(item.getId())
                    .active(true)
                    .supplyOrderDetailId(item.getId())
                    .description(item.getProductName())
                    .brandModel(null)
                    .quantity(item.getQuantity())
                    .unitOfMeasure(item.getUnit())
                    .unitPrice(item.getUnitPrice())
                    .discount(java.math.BigDecimal.ZERO)
                    .tax(java.math.BigDecimal.ZERO)
                    .lineTotal(item.total())
                    .build()).collect(Collectors.toList());
            data.setItems(itemData);
        }

        return data;
    }

    public static PurchaseOrder toDomain(PurchaseOrderData data, List<PurchaseOrderItemData> items) {
        return PurchaseOrder.builder()
                .id(data.getId())
                .code(data.getCode())
                .supplyOrderId(data.getSupplyOrderId())
                .status(data.getStatus())
                .createdAt(calendarToDate(data.getCreatedAtTs()))
                .assignedToUserId(data.getAssignedToUserId())
                .supplier(data.getSupplier() == null ? null
                        : co.com.datacom.domain.models.shared.SupplierInfo.builder()
                                .supplierId(data.getSupplier().getSupplierId())
                                .name(data.getSupplier().getName())
                                .nit(data.getSupplier().getNit())
                                .contactName(data.getSupplier().getContactName())
                                .email(data.getSupplier().getEmail())
                                .phone(data.getSupplier().getPhone())
                                .address(data.getSupplier().getAddress())
                                .build())
                .quotationNumber(data.getQuotationNumber())
                .paymentTerms(data.getPaymentTerms())
                .agreedDeliveryDate(calendarToDate(data.getAgreedDeliveryDate()))
                .rejectionInfo(data.getRejectionInfo())
                .items(items == null ? java.util.List.of()
                        : items.stream().map(i -> co.com.datacom.domain.models.supplyorder.SupplyOrderDetail.builder()
                                .id(i.getSupplyOrderDetailId())
                                .productName(i.getDescription())
                                .quantity(i.getQuantity())
                                .unit(i.getUnitOfMeasure())
                                .unitPrice(i.getUnitPrice())
                                .build()).collect(Collectors.toList()))
                .build();
    }

    private static Calendar dateToCalendar(java.util.Date date) {
        if (date == null)
            return null;
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal;
    }

    private static java.util.Date calendarToDate(Calendar cal) {
        return cal == null ? null : cal.getTime();
    }
}
