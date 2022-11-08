package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.InfraestructuraSalud;

@Repository
public interface IInfraestructuraSaludRepository extends JpaRepository<InfraestructuraSalud, Long> {
	
	@Query(value="SELECT i FROM InfraestructuraSalud i WHERE i.encuesta.id=:id")
    List<InfraestructuraSalud> findByEncuestaId(@Param("id") Long id);
	
}
