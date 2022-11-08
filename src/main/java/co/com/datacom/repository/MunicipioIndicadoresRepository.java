package co.com.datacom.repository;

import co.com.datacom.dto.MunicipioIndicadoresDTO;
import co.com.datacom.entity.Municipio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MunicipioIndicadoresRepository extends JpaRepository<Municipio, Long> {

    @Query(value = "SELECT\n" +
            "\te.id,\n" +
            "\tm.nombreMunicipio municipio,\n" +
            "\tidg.indice_de_desempeno_fiscal fiscal,\n" +
            "\tidg.indice_de_funcionamiento funcionamiento,\n" +
            "\tidg.medidor_desempeno_municipal desempenio \n" +
            "FROM\n" +
            "\tencuestas e\n" +
            "INNER JOIN informacion_general ig ON\n" +
            "\t(ig.encuesta_id = e.id)\n" +
            "INNER JOIN municipio m ON\n" +
            "\t(m.id = ig.id_municipio)\n" +
            "\tinner join departamento d on (d.id = m.departamento_id)\n" +
            "inner join indicadores_de_gestion idg on\n" +
            "\t(idg.encuesta_id = e.id)\n" +
            "WHERE\n" +
            "\te.tipo_encuesta_id = 3 and d.id = :depto",
            nativeQuery=true)
    public List<MunicipioIndicadoresDTO> listar(@Param("depto") Long depto);
}
