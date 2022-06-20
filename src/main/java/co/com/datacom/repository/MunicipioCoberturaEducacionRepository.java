package co.com.datacom.repository;

import co.com.datacom.dto.FilterDepartamentoDTO;
import co.com.datacom.dto.MunicipioCoberturaEducacionDTO;
import co.com.datacom.dto.MunicipioPruebasSaberDTO;
import co.com.datacom.entity.Municipio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MunicipioCoberturaEducacionRepository extends JpaRepository<Municipio, Long> {

    @Query(value = "SELECT\n" +
            "\te.id,\n" +
            "\tm.nombreMunicipio municipio,\n" +
            "\tedu.cobertura_neta_total cobertura\n" +
            "FROM\n" +
            "\tencuestas e\n" +
            "INNER JOIN informacion_general ig ON\n" +
            "\t(ig.encuesta_id = e.id)\n" +
            "INNER JOIN municipio m ON\n" +
            "\t(m.id = ig.id_municipio)\n" +
            "\tinner join departamento d on (d.id = m.departamento_id)\n" +
            "inner join educacion edu on\n" +
            "\t(edu.encuesta_id = e.id)\n" +
            "WHERE\n" +
            "\te.tipo_encuesta_id = 3 and d.id = :depto",
            nativeQuery=true)
    List<MunicipioCoberturaEducacionDTO> listar(@Param("depto") Long depto);

    @Query(value = "SELECT\n" +
            "\te.id,\n" +
            "\tm.nombreMunicipio municipio,\n" +
            "\tedu.puntaje_promedio_saber_matematica matematicas,\n" +
            "\tedu.puntaje_promedio_saber_lectura lectura\n" +
            "FROM\n" +
            "\tencuestas e\n" +
            "INNER JOIN informacion_general ig ON\n" +
            "\t(ig.encuesta_id = e.id)\n" +
            "INNER JOIN municipio m ON\n" +
            "\t(m.id = ig.id_municipio)\n" +
            "\tinner join departamento d on (d.id = m.departamento_id)\n" +
            "inner join educacion edu on\n" +
            "\t(edu.encuesta_id = e.id)\n" +
            "WHERE\n" +
            "\te.tipo_encuesta_id = 3 and d.id = :depto",
            nativeQuery=true)
    List<MunicipioPruebasSaberDTO> pruebasSaber(@Param("depto") Long depto);


}
