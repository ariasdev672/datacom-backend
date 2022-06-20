package co.com.datacom.repository;

import co.com.datacom.entity.PoblacionPorRangoDeEdad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PoblacionPorRangoEdadRepository extends JpaRepository<PoblacionPorRangoDeEdad, Long> {
}
