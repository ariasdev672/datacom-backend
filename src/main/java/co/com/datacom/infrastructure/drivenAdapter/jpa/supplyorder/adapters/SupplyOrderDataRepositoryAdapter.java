package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.adapters;

import co.com.datacom.domain.models.supplyorder.ProcurementStatus;
import co.com.datacom.domain.models.supplyorder.SatisfactionReceipt;
import co.com.datacom.domain.models.shared.SupplierInfo;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.SupplyOrderCodeGenerator;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.SupplyOrderDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyOrderApproverData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyOrderData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SatisfactionReceiptData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplierData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.mappers.SupplyOrderDataMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
public class SupplyOrderDataRepositoryAdapter implements SupplyOrderRepository {
    private final SupplyOrderDataRepository repository;
    private final SupplyOrderCodeGenerator codeGenerator;

    public SupplyOrderDataRepositoryAdapter(SupplyOrderDataRepository repository,
            SupplyOrderCodeGenerator codeGenerator) {
        this.repository = repository;
        this.codeGenerator = codeGenerator;
    }

    @Override
    public void createSupplyOrder(SupplyOrder supplyOrder) {
        // Generar código automáticamente si no existe
        if (supplyOrder.getCode() == null || supplyOrder.getCode().isEmpty()) {
            String generatedCode = codeGenerator.generateCode();
            supplyOrder = supplyOrder.toBuilder()
                    .code(generatedCode)
                    .build();
        }
        createSupplyOrderData(supplyOrder);
    }

    @Override
    public List<SupplyOrder> findByOwnerUserId(String ownerUserId) {
        log.info("Buscando supply orders para el owner: {}", ownerUserId);
        List<SupplyOrderData> supplyOrderDataList = repository.findAll();
        return supplyOrderDataList.stream()
                .map(SupplyOrderDataMapper::toEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<SupplyOrder> findByApproverUserId(String approverUserId) {
        log.info("Buscando supply orders para el aprobador: {}", approverUserId);
        List<SupplyOrderData> supplyOrderDataList = repository.findByApproverUserId(approverUserId);
        return supplyOrderDataList.stream()
                .map(SupplyOrderDataMapper::toEntity)
                .collect(Collectors.toList());
    }

    @Override
    public void updateSupplyOrderApprover(String orderId, String approverId, boolean approved, Date approvalDate,
            String rejectionReason) {
        log.info("Actualizando aprobador de supply order: orderId={}, approverId={}, approved={}", orderId, approverId,
                approved);

        Optional<SupplyOrderData> supplyOrderOpt = repository.findById(orderId);
        if (supplyOrderOpt.isEmpty()) {
            throw new IllegalArgumentException("Supply order no encontrada con ID: " + orderId);
        }

        SupplyOrderData supplyOrder = supplyOrderOpt.get();

        // Buscar el aprobador específico
        Optional<SupplyOrderApproverData> approverOpt = supplyOrder.getApprovers().stream()
                .filter(approver -> approver.getId().equals(approverId))
                .findFirst();

        if (approverOpt.isEmpty()) {
            throw new IllegalArgumentException(
                    "Aprobador no encontrado con ID: " + approverId + " para la orden: " + orderId);
        }

        SupplyOrderApproverData approver = approverOpt.get();

        // Actualizar los campos del aprobador
        approver.setApproved(approved);
        approver.setApprovalDate(approvalDate);
        approver.setRejectionReason(rejectionReason);

        // Actualizar estado global de la orden según decisión
        if (!approved) {
            // Rechazada
            supplyOrder.setState(SupplyOrder.SupplyOrderState.REJECTED);
        } else {
            // Aprobada por este usuario: verificar si todos aprobaron
            boolean allApproved = supplyOrder.getApprovers().stream()
                    .allMatch(a -> a.getApprovalDate() != null && a.isApproved());
            if (allApproved) {
                supplyOrder.setState(SupplyOrder.SupplyOrderState.PENDING_SUPPLY);
            }
        }

        // Guardar los cambios
        repository.save(supplyOrder);

        log.info("Aprobador actualizado exitosamente: orderId={}, approverId={}, approved={}", orderId, approverId,
                approved);
    }

    @Override
    public void updateSupplyOrder(SupplyOrder supplyOrder) {
        log.info("Actualizando supply order: {}", supplyOrder.getId());

        if (supplyOrder.getId() == null || supplyOrder.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de la orden es requerido para la actualización");
        }

        // Verificar que la orden existe
        Optional<SupplyOrderData> existingOrderOpt = repository.findById(supplyOrder.getId());
        if (existingOrderOpt.isEmpty()) {
            throw new IllegalArgumentException("Supply order no encontrada con ID: " + supplyOrder.getId());
        }

        try {
            SupplyOrderData existingOrderData = existingOrderOpt.get();
            SupplyOrderData updatedData = SupplyOrderDataMapper.toData(supplyOrder);

            // Preservar el código original si el nuevo viene null
            if (updatedData.getCode() == null || updatedData.getCode().trim().isEmpty()) {
                updatedData.setCode(existingOrderData.getCode());
                log.info("Preservando código original: {}", existingOrderData.getCode());
            }

            repository.save(updatedData);
            log.info("Supply order actualizada exitosamente: {}", supplyOrder.getId());
        } catch (Exception e) {
            log.error("Error al actualizar supply order: {}, error: {}", supplyOrder.getId(), e.getMessage());
            throw e;
        }
    }

    @Override
    public SupplyOrder findById(String orderId) {
        log.info("Buscando supply order por ID: {}", orderId);

        if (orderId == null || orderId.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de la orden es requerido");
        }

        Optional<SupplyOrderData> supplyOrderOpt = repository.findById(orderId);
        if (supplyOrderOpt.isEmpty()) {
            throw new IllegalArgumentException("Supply order no encontrada con ID: " + orderId);
        }

        return SupplyOrderDataMapper.toEntity(supplyOrderOpt.get());
    }

    // =================== Nuevas operaciones de abastecimiento ===================
    @Override
    public void assignProcurement(String orderId, String assigneeUserId, Date assignedAt) {
        Optional<SupplyOrderData> supplyOrderOpt = repository.findById(orderId);
        if (supplyOrderOpt.isEmpty()) {
            throw new IllegalArgumentException("Supply order no encontrada con ID: " + orderId);
        }
        SupplyOrderData order = supplyOrderOpt.get();
        order.setProcurementAssigneeUserId(assigneeUserId);
        if (assignedAt != null) {
            GregorianCalendar cal = new GregorianCalendar();
            cal.setTime(assignedAt);
            order.setProcurementAssignmentDate(cal);
        } else {
            order.setProcurementAssignmentDate(null);
        }
        order.setProcurementStatus(ProcurementStatus.ASSIGNED);
        repository.save(order);
    }

    @Override
    public void rejectAssignment(String orderId, String assigneeUserId, String reason, Date rejectedAt) {
        Optional<SupplyOrderData> supplyOrderOpt = repository.findById(orderId);
        if (supplyOrderOpt.isEmpty()) {
            throw new IllegalArgumentException("Supply order no encontrada con ID: " + orderId);
        }
        SupplyOrderData order = supplyOrderOpt.get();
        if (order.getProcurementAssigneeUserId() == null
                || !order.getProcurementAssigneeUserId().equals(assigneeUserId)) {
            throw new IllegalStateException("El usuario no es el asignado actual");
        }
        order.setProcurementStatus(ProcurementStatus.RETURNED);
        // Persistimos el motivo en notes como primera aproximación
        String prefix = "[RECHAZO ASIGNADO] ";
        String notes = order.getNotes();
        String newNotes = (notes == null || notes.isBlank() ? "" : notes + "\n") + prefix
                + (reason == null ? "" : reason);
        order.setNotes(newNotes);
        repository.save(order);
    }

    @Override
    public void updateSupplier(String orderId, SupplierInfo supplierInfo) {
        Optional<SupplyOrderData> supplyOrderOpt = repository.findById(orderId);
        if (supplyOrderOpt.isEmpty()) {
            throw new IllegalArgumentException("Supply order no encontrada con ID: " + orderId);
        }
        SupplyOrderData order = supplyOrderOpt.get();
        if (supplierInfo == null) {
            order.setSupplier(null);
        } else {
            SupplierData supplierData = SupplierData.builder()
                    .supplierId(supplierInfo.getSupplierId())
                    .name(supplierInfo.getName())
                    .nit(supplierInfo.getNit())
                    .contactName(supplierInfo.getContactName())
                    .email(supplierInfo.getEmail())
                    .phone(supplierInfo.getPhone())
                    .address(supplierInfo.getAddress())
                    .build();
            order.setSupplier(supplierData);
        }
        repository.save(order);
    }

    @Override
    public void markReceived(String orderId, Date receivedAt) {
        Optional<SupplyOrderData> supplyOrderOpt = repository.findById(orderId);
        if (supplyOrderOpt.isEmpty()) {
            throw new IllegalArgumentException("Supply order no encontrada con ID: " + orderId);
        }
        SupplyOrderData order = supplyOrderOpt.get();
        order.setProcurementStatus(ProcurementStatus.RECEIVED);
        repository.save(order);
    }

    @Override
    public void saveSatisfactionReceipt(String orderId, SatisfactionReceipt receipt) {
        Optional<SupplyOrderData> supplyOrderOpt = repository.findById(orderId);
        if (supplyOrderOpt.isEmpty()) {
            throw new IllegalArgumentException("Supply order no encontrada con ID: " + orderId);
        }
        SupplyOrderData order = supplyOrderOpt.get();
        SatisfactionReceiptData data = null;
        if (receipt != null) {
            GregorianCalendar cal = null;
            if (receipt.getReceivedAt() != null) {
                cal = new GregorianCalendar();
                cal.setTime(receipt.getReceivedAt());
            }
            data = SatisfactionReceiptData.builder()
                    .receivedAt(cal)
                    .accepted(receipt.isAccepted())
                    .rating(receipt.getRating())
                    .comments(receipt.getComments())
                    .ownerUserId(receipt.getOwnerUserId())
                    .build();
        }
        order.setSatisfactionReceipt(data);
        order.setProcurementStatus(ProcurementStatus.CLOSED);
        repository.save(order);
    }

    @Override
    public List<SupplyOrder> findByAssigneeUserId(String assigneeUserId) {
        List<SupplyOrderData> supplyOrderDataList = repository.findAll();
        return supplyOrderDataList.stream()
                .filter(d -> assigneeUserId != null && assigneeUserId.equals(d.getProcurementAssigneeUserId()))
                .map(SupplyOrderDataMapper::toEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<SupplyOrder> findFullyApproved() {
        return repository.findFullyApproved().stream()
                .map(SupplyOrderDataMapper::toEntity)
                .collect(Collectors.toList());
    }

    @Override
    public void cancelSupplyOrder(String orderId, String owner) {
        Optional<SupplyOrderData> supplyOrderOpt = repository.findById(orderId);
        if (supplyOrderOpt.isEmpty()) {
            throw new IllegalArgumentException("Supply order no encontrada con ID: " + orderId);
        }
        SupplyOrderData order = supplyOrderOpt.get();
        if (order.getOwnerUserId() == null || !order.getOwnerUserId().equals(owner)) {
            throw new IllegalStateException("Solo el propietario puede cancelar la orden");
        }
        order.setState(SupplyOrder.SupplyOrderState.CANCELED);
        repository.save(order);
    }

    @Override
    public void reactivateForApprover(String orderId, String approverId, Date reactivatedAt) {
        Optional<SupplyOrderData> supplyOrderOpt = repository.findById(orderId);
        if (supplyOrderOpt.isEmpty()) {
            throw new IllegalArgumentException("Supply order no encontrada con ID: " + orderId);
        }
        SupplyOrderData order = supplyOrderOpt.get();

        // localizar aprobador y resetear su decisión
        Optional<SupplyOrderApproverData> approverOpt = order.getApprovers().stream()
                .filter(a -> a.getId().equals(approverId))
                .findFirst();
        if (approverOpt.isEmpty()) {
            throw new IllegalArgumentException(
                    "Aprobador no encontrado con ID: " + approverId + " para la orden: " + orderId);
        }
        SupplyOrderApproverData approver = approverOpt.get();
        approver.setApprovalDate(null);
        approver.setRejectionReason(null);
        approver.setApproved(false);

        // Recalcular estado global tras reactivación:
        boolean anyRejected = order.getApprovers().stream()
                .anyMatch(a -> a.getApprovalDate() != null && !a.isApproved());
        boolean allApproved = order.getApprovers().stream()
                .allMatch(a -> a.getApprovalDate() != null && a.isApproved());
        boolean anyUndecided = order.getApprovers().stream()
                .anyMatch(a -> a.getApprovalDate() == null);

        if (anyRejected) {
            order.setState(SupplyOrder.SupplyOrderState.REJECTED);
        } else if (allApproved) {
            order.setState(SupplyOrder.SupplyOrderState.PENDING_SUPPLY);
        } else if (anyUndecided) {
            order.setState(SupplyOrder.SupplyOrderState.PENDING_AUTHORIZATION);
        }

        repository.save(order);
    }

    private SupplyOrderData createSupplyOrderData(SupplyOrder supplyOrder) {
        SupplyOrderData data = SupplyOrderDataMapper.toData(supplyOrder);
        return this.repository.save(data);
    }
}
