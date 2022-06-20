package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Producto;

@Repository
public interface IProductosRepository extends JpaRepository<Producto, Long> {
	
	@Query(value="SELECT p FROM Producto p WHERE p.encuesta.id=:id")
    List<Producto> findByEncuestaId(@Param("id") Long id);
}
