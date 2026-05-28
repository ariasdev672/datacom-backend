package co.com.datacom.domain.usecase.requisicion;

import co.com.datacom.domain.models.requisicion.Requisicion;
import co.com.datacom.domain.models.requisicion.RequisicionStatus;
import co.com.datacom.domain.models.requisicion.gateway.RequisicionRepository;
import lombok.RequiredArgsConstructor;

/**
 * Creates a new purchase requisition with status BORRADOR.
 * Calculates totalItem for each line before persisting.
 */
@RequiredArgsConstructor
public class CreateRequisicionUseCase {

    private final RequisicionRepository repository;

    public Requisicion execute(Requisicion requisicion) {
        // Set initial status
        requisicion.setStatus(RequisicionStatus.BORRADOR);

        // Calculate totalItem for each line item
        if (requisicion.getItems() != null) {
            requisicion.getItems().forEach(item -> {
                if (item.getPrecioUnitario() != null) {
                    item.setTotalItem(
                        item.getPrecioUnitario()
                            .multiply(java.math.BigDecimal.valueOf(item.getCantidad()))
                    );
                }
            });
        }

        return repository.save(requisicion);
    }
}
