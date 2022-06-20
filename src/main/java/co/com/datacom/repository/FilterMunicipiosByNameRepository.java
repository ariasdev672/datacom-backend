package co.com.datacom.repository;

import co.com.datacom.dto.FilterMunicipioDTO;
import co.com.datacom.entity.Municipio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FilterMunicipiosByNameRepository extends JpaRepository<Municipio, Long> {

    @Query(value = "SELECT e.id, d.nombreDepartamento departamento, m.nombreMunicipio municipio, ig.alcalde, ig.telefono_alcalde telefono, ig.direccion_alcaldia direccion FROM encuestas e \n" +
            "INNER JOIN informacion_general ig ON (ig.encuesta_id = e.id)\n" +
            "INNER JOIN municipio m ON (m.id = ig.id_municipio)\n" +
            "inner join departamento d on (d.id = m.departamento_id)\n" +
            "WHERE e.tipo_encuesta_id = 3 AND m.nombreMunicipio LIKE %:name%",
            nativeQuery=true)
    List<FilterMunicipioDTO> filtrar(@Param("name") String name);

}
