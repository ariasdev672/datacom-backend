package co.com.datacom.repository;

import co.com.datacom.dto.MunicipioPoliticasDTO;
import co.com.datacom.entity.Municipio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MunicipioPoliticasRepository extends JpaRepository<Municipio, Long> {

    @Query(value = "SELECT\n" +
            "\te.id,\n" +
            "\tm.nombreMunicipio municipio,\n" +
            "\tp.nombre,\n" +
            "\tpp.ano anio,\n" +
            "\tpp.numero\n" +
            "FROM\n" +
            "\tencuestas e\n" +
            "INNER JOIN informacion_general ig ON\n" +
            "\t(ig.encuesta_id = e.id)\n" +
            "INNER JOIN municipio m ON\n" +
            "\t(m.id = ig.id_municipio)\n" +
            "\tinner join departamento d on (d.id = m.departamento_id)\n" +
            "inner join politica_publica pp on\n" +
            "\t(pp.encuesta_id = e.id)\n" +
            "\tinner join parametro p on (pp.politica_id = p.id)\n" +
            "WHERE\n" +
            "\te.tipo_encuesta_id = 3\n" +
            "\torder by m.nombreMunicipio",
            nativeQuery=true)
    List<MunicipioPoliticasDTO> listar();
}
