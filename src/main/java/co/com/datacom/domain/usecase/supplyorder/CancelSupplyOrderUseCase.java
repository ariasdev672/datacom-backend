package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;

import java.util.Date;

public class CancelSupplyOrderUseCase {
    private final SupplyOrderRepository supplyOrderRepository;

    public CancelSupplyOrderUseCase(SupplyOrderRepository supplyOrderRepository) {
        this.supplyOrderRepository = supplyOrderRepository;
    }

    public void execute(String orderId, String userId, String cancelReason) {
        SupplyOrder order = supplyOrderRepository.findById(orderId);

        if (!order.canBeCancelledByUser(userId)) {
            throw new IllegalStateException("Solo se permite cancelar la orden por el usuario que la creó");
        }

        if (!order.canBeCancelledByState(order.getState())) {
            throw new IllegalStateException("No se puede cancelar la orden porque se encuentra en estado: " + order.getState());
        }

        String existingNotes = order.getNotes();
        String appendedNotes = (existingNotes == null || existingNotes.isBlank())
                ? "[CANCELADA] " + (cancelReason == null ? "" : cancelReason)
                : existingNotes + "\n" + "[CANCELADA] " + (cancelReason == null ? "" : cancelReason);

        SupplyOrder updated = order.toBuilder()
                .stateReason(cancelReason)
                .stateDate(new Date())
                .state(SupplyOrder.SupplyOrderState.CANCELED)
                .notes(appendedNotes)
                .build();

        supplyOrderRepository.updateSupplyOrder(updated);
    }
}
