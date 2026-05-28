package co.com.datacom.domain.usecase.ordencompra;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.List;

import co.com.datacom.domain.models.ordencompra.Condiciones;
import co.com.datacom.domain.models.ordencompra.OrdenCompra;
import co.com.datacom.domain.models.ordencompra.OrdenItem;
import co.com.datacom.domain.models.ordencompra.enums.FormaPago;
import co.com.datacom.domain.models.ordencompra.enums.OrdenStatus;
import co.com.datacom.domain.models.ordencompra.gateway.OrdenCompraRepository;
import co.com.datacom.domain.models.proveedor.ProveedorMaestro;
import co.com.datacom.domain.models.proveedor.enums.EstadoProveedor;
import co.com.datacom.domain.models.proveedor.gateway.ProveedorMaestroRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class OrdenCompraUseCase {

    private final OrdenCompraRepository repository;
    private final ProveedorMaestroRepository proveedorRepository;

    public OrdenCompra create(OrdenCompra ordenCompra) {
        // Validar proveedor activo
        if (ordenCompra.getProveedorId() != null) {
            validateProveedorActivo(ordenCompra.getProveedorId());
        }

        // Validar plazo pago condicional
        validatePlazoPago(ordenCompra.getCondiciones());

        // Validar fechas coherentes
        validateFechaEntrega(ordenCompra);

        // Generar consecutivo OC-{YYYY}-{NNN}
        String consecutivo = generateConsecutivo();
        ordenCompra.setConsecutivo(consecutivo);

        // Si no tiene numero legacy, usar consecutivo
        if (ordenCompra.getNumero() == null || ordenCompra.getNumero().isBlank()) {
            ordenCompra.setNumero(consecutivo);
        } else {
            if (repository.existsByNumero(ordenCompra.getNumero())) {
                throw new IllegalArgumentException("El número de orden ya existe: " + ordenCompra.getNumero());
            }
        }

        calculateTotals(ordenCompra);
        ordenCompra.setStatus(OrdenStatus.BORRADOR);
        ordenCompra.setCreatedAt(LocalDateTime.now());
        ordenCompra.setUpdatedAt(LocalDateTime.now());

        return repository.save(ordenCompra);
    }

    public OrdenCompra update(String id, OrdenCompra input) {
        OrdenCompra existing = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Orden no encontrada: " + id));

        if (input.getDescripcionCompra() != null)
            existing.setDescripcionCompra(input.getDescripcionCompra());
        if (input.getAreaSolicitante() != null)
            existing.setAreaSolicitante(input.getAreaSolicitante());
        if (input.getComprador() != null)
            existing.setComprador(input.getComprador());
        if (input.getFecha() != null)
            existing.setFecha(input.getFecha());
        if (input.getEmpresa() != null)
            existing.setEmpresa(input.getEmpresa());
        if (input.getProyecto() != null)
            existing.setProyecto(input.getProyecto());
        if (input.getObservaciones() != null)
            existing.setObservaciones(input.getObservaciones());
        if (input.getRecomendaciones() != null)
            existing.setRecomendaciones(input.getRecomendaciones());
        if (input.getAprobaciones() != null)
            existing.setAprobaciones(input.getAprobaciones());

        if (input.getProveedorId() != null) {
            validateProveedorActivo(input.getProveedorId());
            existing.setProveedorId(input.getProveedorId());
        }

        if (input.getPorcentajeIva() != null) {
            existing.setPorcentajeIva(input.getPorcentajeIva());
        }

        if (input.getCondiciones() != null) {
            validatePlazoPago(input.getCondiciones());
            existing.setCondiciones(input.getCondiciones());
        }

        if (input.getItems() != null) {
            existing.setItems(input.getItems());
            calculateTotals(existing);
        }

        existing.setUpdatedAt(LocalDateTime.now());
        return repository.save(existing);
    }

    public OrdenCompra getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Orden no encontrada: " + id));
    }

    public List<OrdenCompra> getAll(String statusFilter) {
        if (statusFilter != null && !statusFilter.isEmpty()) {
            return repository.findByStatus(OrdenStatus.valueOf(statusFilter));
        }
        return repository.findAll();
    }

    public List<OrdenCompra> getAllFiltered(String status, String proveedorId) {
        if (proveedorId != null && !proveedorId.isEmpty()) {
            return repository.findByProveedorId(proveedorId);
        }
        if (status != null && !status.isEmpty()) {
            return repository.findByStatus(OrdenStatus.valueOf(status));
        }
        return repository.findAll();
    }

    public OrdenCompra updateStatus(String id, OrdenStatus newStatus) {
        OrdenCompra existing = getById(id);
        existing.setStatus(newStatus);
        existing.setUpdatedAt(LocalDateTime.now());
        return repository.save(existing);
    }

    public OrdenCompra updateItems(String id, List<OrdenItem> items) {
        OrdenCompra existing = getById(id);
        existing.setItems(items);
        calculateTotals(existing);
        existing.setUpdatedAt(LocalDateTime.now());
        return repository.save(existing);
    }

    public OrdenCompra updateCondiciones(String id, Condiciones condiciones) {
        OrdenCompra existing = getById(id);
        validatePlazoPago(condiciones);
        existing.setCondiciones(condiciones);
        existing.setUpdatedAt(LocalDateTime.now());
        return repository.save(existing);
    }

    public void delete(String id) {
        repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Orden no encontrada: " + id));
        repository.deleteById(id);
    }

    // ============ Private helpers ============

    private void calculateTotals(OrdenCompra orden) {
        BigDecimal subtotal = BigDecimal.ZERO;

        if (orden.getItems() != null) {
            for (int i = 0; i < orden.getItems().size(); i++) {
                OrdenItem item = orden.getItems().get(i);
                item.setNumeroItem(i + 1);
                BigDecimal totalItem = item.getValorUnitario()
                        .multiply(BigDecimal.valueOf(item.getCantidad()));
                item.setValorTotal(totalItem);
                subtotal = subtotal.add(totalItem);
            }
        }

        orden.setSubtotal(subtotal);
        double ivaValue = orden.getPorcentajeIva() != null ? orden.getPorcentajeIva() : 19.0;
        BigDecimal ivaAmount = subtotal.multiply(BigDecimal.valueOf(ivaValue / 100.0))
                .setScale(2, RoundingMode.HALF_UP);
        orden.setIva(ivaAmount);
        orden.setTotalOrden(subtotal.add(ivaAmount));
        orden.setTotalPagar(subtotal.add(ivaAmount));
    }

    private String generateConsecutivo() {
        int currentYear = Year.now().getValue();
        long count = repository.countByConsecutivoYear(currentYear);
        long nextNumber = count + 1;
        return String.format("OCS-%03d-%d", currentYear, nextNumber);
    }

    private void validateProveedorActivo(String proveedorId) {
        ProveedorMaestro prov = proveedorRepository.findById(proveedorId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "El proveedor no existe o está inactivo: " + proveedorId));
        if (prov.getEstado() != EstadoProveedor.ACTIVO) {
            throw new IllegalArgumentException(
                    "El proveedor no existe o está inactivo: " + proveedorId);
        }
    }

    private void validatePlazoPago(Condiciones condiciones) {
        if (condiciones == null)
            return;
        if (condiciones.getFormaPago() != null
                && condiciones.getFormaPago() != FormaPago.CONTADO
                && (condiciones.getPlazoPago() == null || condiciones.getPlazoPago() < 1)) {
            throw new IllegalArgumentException(
                    "El plazo de pago es requerido y debe ser >= 1 cuando la forma de pago no es CONTADO");
        }
    }

    private void validateFechaEntrega(OrdenCompra orden) {
        if (orden.getCondiciones() != null
                && orden.getCondiciones().getFechaEntrega() != null) {
            LocalDate fechaRef = orden.getFecha() != null ? orden.getFecha() : orden.getFechaEmision();
            if (fechaRef != null && orden.getCondiciones().getFechaEntrega().isBefore(fechaRef)) {
                throw new IllegalArgumentException(
                        "La fecha de entrega no puede ser anterior a la fecha de la orden");
            }
        }
    }
}
