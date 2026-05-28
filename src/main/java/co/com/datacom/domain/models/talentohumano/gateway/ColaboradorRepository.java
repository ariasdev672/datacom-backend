package co.com.datacom.domain.models.talentohumano.gateway;

import co.com.datacom.domain.models.talentohumano.Colaborador;
import java.util.List;

public interface ColaboradorRepository {
    Colaborador save(Colaborador colaborador);
    List<Colaborador> findAll();
    boolean existsById(String id);
    void deleteById(String id);
}
