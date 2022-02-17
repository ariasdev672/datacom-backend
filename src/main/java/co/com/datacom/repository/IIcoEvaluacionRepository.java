package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import co.com.datacom.entity.IcoEvaluacion;

@Repository
public interface IIcoEvaluacionRepository extends JpaRepository<IcoEvaluacion, Long> {

	@Query(value = "SELECT i FROM IcoEvaluacion i WHERE i.jac.id = :jacID")  
	List<IcoEvaluacion> listarPorJacId(@Param("jacID") Long jacID);
}
