package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.PersonalInstitucionEducativa;

@Repository
public interface PersonalInstitucionEducacionRepository extends JpaRepository<PersonalInstitucionEducativa, Long> {
	
	@Query(value="SELECT p FROM PersonalInstitucionEducativa p WHERE p.intitucionesEducativas.id=:id")
    List<PersonalInstitucionEducativa> findByInstitucion_Id(@Param("id") Long id);
}
