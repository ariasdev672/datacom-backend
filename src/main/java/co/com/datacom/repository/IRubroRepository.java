package co.com.datacom.repository;

import co.com.datacom.domain.models.rubros.Rubro;

import java.util.List;
import java.util.Optional;

public interface IRubroRepository {
  Optional<Rubro> save(Rubro rubro);
  Optional<Rubro> update(Rubro rubro);

  Optional<Rubro> findById(String id);

  Optional<List<Rubro>> findAll();

  void deleteById(String id);

  Optional<Boolean> existsById(String id);

  Optional<List<Rubro>> findAllByPlanId(String planId);
}
