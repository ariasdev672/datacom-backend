package co.com.datacom.domain.models.talentohumano.gateway;

import co.com.datacom.domain.models.talentohumano.Colaborador;
import java.util.List;
import java.util.Optional;

public interface ColaboradorRepository {
    Colaborador save(Colaborador colaborador);
    List<Colaborador> findAll();
    Optional<Colaborador> findById(String id);
    boolean existsById(String id);
    void deleteById(String id);
}
