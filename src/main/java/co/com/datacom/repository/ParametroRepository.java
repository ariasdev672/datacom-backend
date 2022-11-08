package co.com.datacom.repository;

import co.com.datacom.entity.Parametro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParametroRepository extends JpaRepository<Parametro, Long> {
    @Query(value = "SELECT p FROM Parametro p WHERE p.categoria.codigo IN (:categoria)")  
    List<Parametro> finByCategoria_Id(@Param("categoria") List<String> categoria);
}
