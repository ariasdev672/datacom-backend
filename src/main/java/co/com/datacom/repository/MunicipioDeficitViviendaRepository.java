package co.com.datacom.repository;

import co.com.datacom.dto.MunicipioCoberturaEducacionDTO;
import co.com.datacom.dto.MunicipioDeficitViviendaDTO;
import co.com.datacom.entity.Municipio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MunicipioDeficitViviendaRepository extends JpaRepository<Municipio, Long> {

    @Query(value = "SELECT\n" +
            "\te.id,\n" +
            "\tm.nombreMunicipio municipio,\n" +
            "\tv.deficit_cualitativo cualitativo,\n" +
            "\tv.deficit_cuantitativo cuantitativo\n" +
            "FROM\n" +
            "\tencuestas e\n" +
            "INNER JOIN informacion_general ig ON\n" +
            "\t(ig.encuesta_id = e.id)\n" +
            "INNER JOIN municipio m ON\n" +
            "\t(m.id = ig.id_municipio)\n" +
            "inner join vivienda v on\n" +
            "\t(v.encuesta_id = e.id)\n" +
            "WHERE\n" +
            "\te.tipo_encuesta_id = 3",
            nativeQuery=true)
    List<MunicipioDeficitViviendaDTO> listar();
}
