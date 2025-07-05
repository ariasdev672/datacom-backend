package co.com.datacom.repository;

import co.com.datacom.entity.Parametro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParametroRepository extends JpaRepository<Parametro, Long> {
    @Query(value = "SELECT p FROM Parametro p WHERE p.categoria.codigo IN (:categoria)")  
    List<Parametro> finByCategoria_Id(@Param("categoria") List<String> categoria);

    //@Query("SELECT p FROM Parametro p WHERE p.categoria.codigo = :categoria AND p.estado = 1 ORDER BY p.id DESC")
    @Query(value="SELECT * FROM parametro p "
            + "WHERE p.idCategoria=:categoria AND p.estado=1 ORDER BY p.id DESC LIMIT 1", nativeQuery=true)
    Parametro findFirstByCategoriaAndEstadoOrderByIdAsc(@Param("categoria") String categoria);
}
