package co.com.datacom.domain.usecase.requisicion;

import co.com.datacom.domain.models.requisicion.Requisicion;
import co.com.datacom.domain.models.requisicion.RequisicionItem;
import co.com.datacom.domain.models.requisicion.gateway.RequisicionRepository;
import co.com.datacom.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;

import java.util.List;

/**
 * Replaces the list of items for a specific Requisicion.
 * Recalculates totalItem for each new item before replacing.
 */
@RequiredArgsConstructor
public class UpdateRequisicionItemsUseCase {

    private final RequisicionRepository repository;

    public Requisicion execute(String id, List<RequisicionItem> newItems) {
        // Enforce validations before delegating to repository
        if (!repository.findById(id).isPresent()) {
            throw new NotFoundException("Requisición no encontrada: " + id);
        }

        if (newItems != null) {
            newItems.forEach(item -> {
                if (item.getPrecioUnitario() != null) {
                    item.setTotalItem(
                        item.getPrecioUnitario()
                            .multiply(java.math.BigDecimal.valueOf(item.getCantidad()))
                    );
                }
            });
        }

        return repository.updateItems(id, newItems);
    }
}
