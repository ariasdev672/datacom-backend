package co.com.datacom.domain.models.terceros.gateway;

import co.com.datacom.domain.models.terceros.TerceroDomain;

import java.util.List;

public interface TerceroDomainGateway {
    TerceroDomain findById(String id);
    List<TerceroDomain> findAll();
    TerceroDomain save(TerceroDomain domain);
    List<TerceroDomain> saveAll(List<TerceroDomain> domainList);
    TerceroDomain findByIdentificacion(String identificacion);
    void deleteById(String id);
}
