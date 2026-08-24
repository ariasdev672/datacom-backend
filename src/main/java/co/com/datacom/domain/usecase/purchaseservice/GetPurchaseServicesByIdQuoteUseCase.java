package co.com.datacom.domain.usecase.purchaseservice;

import co.com.datacom.domain.models.purchaseservice.PurchaseService;
import co.com.datacom.domain.models.purchaseservice.gateway.PurchaseServiceRepository;
import co.com.datacom.exceptions.NotFoundException;

import java.util.List;

public class GetPurchaseServicesByIdQuoteUseCase {
    private final PurchaseServiceRepository repository;

    public GetPurchaseServicesByIdQuoteUseCase(PurchaseServiceRepository repository) {
        this.repository = repository;
    }

    public List<PurchaseService> execute(String idQuote) {
        List<PurchaseService> result = repository.findByIdQuote(idQuote);
        if (result == null || result.isEmpty()) {
            throw new NotFoundException(
                    "Órdenes de compra-servicio no encontradas con id_quote: " + idQuote);
        }
        return result;
    }
}
