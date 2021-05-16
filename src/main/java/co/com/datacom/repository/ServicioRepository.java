package co.com.datacom.repository;

import co.com.datacom.entity.CoberturaEnServicios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.security.Provider;

@Repository
public interface ServicioRepository extends JpaRepository<CoberturaEnServicios, Long> {
}
