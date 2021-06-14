package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.IcoPlanTrabajoDetalle;

@Repository
public interface IIcoPlanTrabajoDetalleRepository extends JpaRepository<IcoPlanTrabajoDetalle, Long> {

}
