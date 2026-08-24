package co.com.datacom.infrastructure.drivenAdapter.jpa.talentohumano;

import co.com.datacom.domain.models.talentohumano.Colaborador;
import co.com.datacom.domain.models.talentohumano.gateway.ColaboradorRepository;
//import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

//@Repository
public class MockColaboradorRepository implements ColaboradorRepository {
    private final Map<String, Colaborador> DB = new HashMap<>();

    @Override
    public Colaborador save(Colaborador colaborador) {
        DB.put(colaborador.getId(), colaborador);
        return colaborador;
    }

    @Override
    public List<Colaborador> findAll() {
        return new ArrayList<>(DB.values());
    }

    @Override
    public Optional<Colaborador> findById(String id) {
        return Optional.ofNullable(DB.get(id));
    }

    @Override
    public boolean existsById(String id) {
        return DB.containsKey(id);
    }

    @Override
    public void deleteById(String id) {
        DB.remove(id);
    }
}
