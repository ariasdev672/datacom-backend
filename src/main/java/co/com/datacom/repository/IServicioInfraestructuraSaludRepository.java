package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.ServicioInfraestructuraSalud;

@Repository
public interface IServicioInfraestructuraSaludRepository extends JpaRepository<ServicioInfraestructuraSalud, Long> {

	@Query(value="SELECT s FROM ServicioInfraestructuraSalud s WHERE s.infraestructuraSalud.id=:id")
    List<ServicioInfraestructuraSalud> findByInstitucion_Id(@Param("id") Long id);
	
}
