package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.PersonaInfraestructuraSalud;

@Repository
public interface IPersonalInfraestructuraSaludRepository extends JpaRepository<PersonaInfraestructuraSalud, Long> {
	@Query(value="SELECT p FROM PersonaInfraestructuraSalud p WHERE p.infraestructuraSalud.id=:id")
    List<PersonaInfraestructuraSalud> findByInstitucion_Id(@Param("id") Long id);
}
