package co.com.datacom.repository;

import co.com.datacom.entity.Municipio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MunicipioRepository extends JpaRepository<Municipio, Long> {

    @Query(value="SELECT m FROM Municipio m WHERE m.departamento.id=:id")
    List<Municipio> findByDepartamento_Id(@Param("id") Long id);
}
