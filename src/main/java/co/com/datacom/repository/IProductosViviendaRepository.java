package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.ProductosVivienda;

@Repository
public interface IProductosViviendaRepository extends JpaRepository<ProductosVivienda, Long> {
	
	@Query(value="SELECT p FROM ProductosVivienda p WHERE p.encuesta.id=:id")
    List<ProductosVivienda> findByEncuestaId(@Param("id") Long id);

}
