package co.com.datacom.repository;

import co.com.datacom.domain.models.rubros.Rubro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface RubroJpaRepository extends JpaRepository<Rubro, String> {
    @Query("SELECT r FROM Rubro r WHERE r.planId = :planId")
    Optional<List<Rubro>> findAllByPlanId(String planId);
}
