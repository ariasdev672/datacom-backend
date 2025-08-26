package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.mappers;

import co.com.datacom.domain.models.supplyorder.SatisfactionReceipt;
import co.com.datacom.domain.models.supplyorder.ShippingAddress;
import co.com.datacom.domain.models.supplyorder.SupplierInfo;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SatisfactionReceiptData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplierData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyOrderData;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.Calendar;
import java.util.Date;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyOrderDataMapper {

        public static SupplyOrderData toData(SupplyOrder supplyOrder) {
                SupplyOrderData supplyOrderData = SupplyOrderData.builder()
                                .id(supplyOrder.getId())
                                .code(supplyOrder.getCode())
                                .state(supplyOrder.getState())
                                .availableBudget(supplyOrder.getAvailableBudget())
                                .subdireccion(supplyOrder.getSubdireccion())
                                .approvalLevel(supplyOrder.getApprovalLevel()) // ⭐ Usar enum directamente
                                .description(supplyOrder.getDescription())
                                .warranty(supplyOrder.getWarranty())
                                .ownerUserId(supplyOrder.getOwnerUserId())
                                .address(supplyOrder.getShippingAddress().getAddress())
                                .contact(supplyOrder.getShippingAddress().getContact())
                                .cellphone(supplyOrder.getShippingAddress().getCellphone())
                                .ciudad(supplyOrder.getShippingAddress().getCiudad())
                                .departamento(supplyOrder.getShippingAddress().getDepartamento())
                                .deliveryDate(supplyOrder.getShippingAddress().getDeliveryDate())
                                .notes(supplyOrder.getNotes())
                                .procurementStatus(supplyOrder.getProcurementStatus())
                                .procurementAssigneeUserId(supplyOrder.getProcurementAssigneeUserId())
                                .procurementAssignmentDate(dateToCalendar(supplyOrder.getProcurementAssignmentDate()))
                                .supplier(toSupplierData(supplyOrder.getSupplier()))
                                .satisfactionReceipt(toReceiptData(supplyOrder.getSatisfactionReceipt()))
                                .build();

                if (supplyOrder.getDetails() != null) {
                        supplyOrderData.setDetails(supplyOrder.getDetails().stream()
                                        .map(SupplyOrderDetailDataMapper::toData)
                                        .toList());
                }
                if (supplyOrder.getApprovers() != null) {
                        supplyOrderData.setApprovers(supplyOrder.getApprovers().stream()
                                        .map(SupplyOrderApproverDataMapper::toData)
                                        .toList());
                }
                if (supplyOrder.getPlanItems() != null) {
                        supplyOrderData.setPlanItems(supplyOrder.getPlanItems().stream()
                                        .map(SupplyOrderPlanItemDataMapper::toData)
                                        .toList());
                }
                return supplyOrderData;
        }

        public static SupplyOrder toEntity(SupplyOrderData supplyOrderData) {
                if (supplyOrderData == null) {
                        return null;
                }

                ShippingAddress shippingAddress = ShippingAddress.builder()
                                .address(supplyOrderData.getAddress())
                                .contact(supplyOrderData.getContact())
                                .cellphone(supplyOrderData.getCellphone())
                                .deliveryDate(supplyOrderData.getDeliveryDate())
                                .ciudad(supplyOrderData.getCiudad())
                                .departamento(supplyOrderData.getDepartamento())
                                .build();

                return SupplyOrder.builder()
                                .id(supplyOrderData.getId())
                                .code(supplyOrderData.getCode())
                                .subdireccion(supplyOrderData.getSubdireccion())
                                .approvalLevel(supplyOrderData.getApprovalLevel()) // ⭐ Usar enum directamente
                                .state(supplyOrderData.getState())
                                .availableBudget(supplyOrderData.getAvailableBudget())
                                .description(supplyOrderData.getDescription())
                                .warranty(supplyOrderData.getWarranty())
                                .ownerUserId(supplyOrderData.getOwnerUserId())
                                .notes(supplyOrderData.getNotes())
                                .procurementStatus(supplyOrderData.getProcurementStatus())
                                .procurementAssigneeUserId(supplyOrderData.getProcurementAssigneeUserId())
                                .procurementAssignmentDate(
                                                calendarToDate(supplyOrderData.getProcurementAssignmentDate()))
                                .supplier(toSupplierInfo(supplyOrderData.getSupplier()))
                                .satisfactionReceipt(toReceipt(supplyOrderData.getSatisfactionReceipt()))
                                .shippingAddress(shippingAddress)
                                .details(supplyOrderData.getDetails() != null ? supplyOrderData.getDetails().stream()
                                                .map(SupplyOrderDetailDataMapper::toEntity)
                                                .collect(Collectors.toList()) : null)
                                .approvers(supplyOrderData.getApprovers() != null
                                                ? supplyOrderData.getApprovers().stream()
                                                                .map(SupplyOrderApproverDataMapper::toEntity)
                                                                .collect(Collectors.toList())
                                                : null)
                                .planItems(supplyOrderData.getPlanItems() != null
                                                ? supplyOrderData.getPlanItems().stream()
                                                                .map(SupplyOrderPlanItemDataMapper::toEntity)
                                                                .collect(Collectors.toList())
                                                : null)
                                .build();
        }

        private static SupplierData toSupplierData(SupplierInfo supplier) {
                if (supplier == null)
                        return null;
                return SupplierData.builder()
                                .supplierId(supplier.getSupplierId())
                                .name(supplier.getName())
                                .nit(supplier.getNit())
                                .contactName(supplier.getContactName())
                                .email(supplier.getEmail())
                                .phone(supplier.getPhone())
                                .address(supplier.getAddress())
                                .build();
        }

        private static SupplierInfo toSupplierInfo(SupplierData supplierData) {
                if (supplierData == null)
                        return null;
                return SupplierInfo.builder()
                                .supplierId(supplierData.getSupplierId())
                                .name(supplierData.getName())
                                .nit(supplierData.getNit())
                                .contactName(supplierData.getContactName())
                                .email(supplierData.getEmail())
                                .phone(supplierData.getPhone())
                                .address(supplierData.getAddress())
                                .build();
        }

        private static SatisfactionReceiptData toReceiptData(SatisfactionReceipt receipt) {
                if (receipt == null)
                        return null;
                Calendar cal = Calendar.getInstance();
                Date date = receipt.getReceivedAt();
                if (date != null) {
                        cal.setTime(date);
                } else {
                        cal = null;
                }
                return SatisfactionReceiptData.builder()
                                .receivedAt(cal)
                                .accepted(receipt.isAccepted())
                                .rating(receipt.getRating())
                                .comments(receipt.getComments())
                                .ownerUserId(receipt.getOwnerUserId())
                                .build();
        }

        private static SatisfactionReceipt toReceipt(SatisfactionReceiptData data) {
                if (data == null)
                        return null;
                return SatisfactionReceipt.builder()
                                .receivedAt(calendarToDate(data.getReceivedAt()))
                                .accepted(Boolean.TRUE.equals(data.getAccepted()))
                                .rating(data.getRating())
                                .comments(data.getComments())
                                .ownerUserId(data.getOwnerUserId())
                                .build();
        }

        private static Calendar dateToCalendar(Date date) {
                if (date == null)
                        return null;
                Calendar cal = Calendar.getInstance();
                cal.setTime(date);
                return cal;
        }

        private static Date calendarToDate(Calendar cal) {
                if (cal == null)
                        return null;
                return cal.getTime();
        }
}
