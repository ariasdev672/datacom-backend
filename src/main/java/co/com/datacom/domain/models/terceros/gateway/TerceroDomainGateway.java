package co.com.datacom.domain.models.terceros.gateway;

import co.com.datacom.domain.models.terceros.TerceroDomain;

public interface TerceroDomainGateway {
    TerceroDomain findById(String id);
}
