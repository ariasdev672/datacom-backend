package co.com.datacom.repository;

import co.com.datacom.entity.CalidadDeVida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CalidadDeVidaRepository extends JpaRepository<CalidadDeVida, Long> {
}
