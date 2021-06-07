package co.com.datacom.repository;

import co.com.datacom.entity.PersonalInstitucionEducativa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonalInstitucionEducacionRepository extends JpaRepository<PersonalInstitucionEducativa, Long> {
}
