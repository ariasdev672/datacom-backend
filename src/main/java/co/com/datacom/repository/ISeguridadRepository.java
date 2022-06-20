package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Seguridad;

@Repository
public interface ISeguridadRepository extends JpaRepository<Seguridad, Long> {

}
