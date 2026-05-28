package co.com.datacom.domain.usecase.terceros;

import co.com.datacom.domain.models.terceros.gateway.TerceroDomainGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DeleteTerceroUseCase {
    private final TerceroDomainGateway gateway;

    public void execute(String id) {
        gateway.deleteById(id);
    }
}
