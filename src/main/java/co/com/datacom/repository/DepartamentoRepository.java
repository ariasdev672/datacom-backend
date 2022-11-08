package co.com.datacom.repository;

import co.com.datacom.entity.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartamentoRepository extends JpaRepository<Departamento, Long> {
    @Query(value="SELECT d FROM Departamento d WHERE d.pais.id=:id")
    List<Departamento> findByPais_Id(@Param("id") Long id);
}
