package co.com.datacom.repository;

import co.com.datacom.entity.ActividadEconomica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ActividadesEconomicasRepository extends JpaRepository<ActividadEconomica, Long> {
    List<ActividadEconomica> findByEncuesta_Id(@Param("id") Long id);
}
