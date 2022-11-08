package co.com.datacom.repository;

import co.com.datacom.dto.IcoRadarDTO;
import co.com.datacom.entity.IcoTema;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IcoRadarRepository extends JpaRepository<IcoTema, Long> {

    @Query(value = "select it.descripcion tema, ROUND(AVG(ida.calificacion),2) calificacion, 3 as total, ida.id from ico_detalle_autoevaluacion ida \n" +
            "inner join ico_evaluacion ie ON (ie.id = ida.evaluacion_id)\n" +
            "inner join jac j on (ie.jac_id = j.id)\n" +
            "inner join ico_indicador ii on (ida.indicador_id = ii.id)\n" +
            "inner join ico_tema it on (ii.tema_id = it.id)\n" +
            "where ida.evaluacion_id = :ico\n" +
            "group BY it.descripcion ",
            nativeQuery=true)
    List<IcoRadarDTO> listar(@Param("ico") Long ico);
}
