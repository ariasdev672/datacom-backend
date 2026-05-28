package co.com.datacom.domain.usecase.terceros;

import co.com.datacom.domain.models.terceros.TerceroDomain;
import co.com.datacom.domain.models.terceros.gateway.TerceroDomainGateway;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class GetTercerosUseCase {
    private final TerceroDomainGateway gateway;

    public List<TerceroDomain> execute() {
        return gateway.findAll();
    }
}
