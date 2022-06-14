package co.com.datacom.repository;

import co.com.datacom.dto.FilterDepartamentoDTO;
import co.com.datacom.entity.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DepartamentoListRepository extends JpaRepository<Departamento, Long> {

    @Query(value = "SELECT\n" +
            "\tDISTINCT \n" +
            "\td.id,\n" +
            "\td.nombreDepartamento name\n" +
            "FROM\n" +
            "\tencuestas e\n" +
            "INNER JOIN informacion_general ig ON\n" +
            "\t(ig.encuesta_id = e.id)\n" +
            "INNER JOIN municipio m ON\n" +
            "\t(m.id = ig.id_municipio)\n" +
            "inner join departamento d on\n" +
            "\t(d.id = m.departamento_id)\n" +
            "order by\n" +
            "\td.nombreDepartamento asc",
            nativeQuery=true)
    List<FilterDepartamentoDTO> listar();

}
