package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.IcoPlanTrabajo;

@Repository
public interface IIcoPlanTrabajoRepository extends JpaRepository<IcoPlanTrabajo, Long> {
	
	@Query(value="SELECT p FROM IcoPlanTrabajo p WHERE p.encuesta.id=:id")
	IcoPlanTrabajo findByEncuestaID(@Param("id") Long id);

}
