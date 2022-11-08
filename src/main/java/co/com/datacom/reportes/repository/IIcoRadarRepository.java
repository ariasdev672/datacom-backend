package co.com.datacom.reportes.repository;

import co.com.datacom.entity.IcoEvaluacion;
import co.com.datacom.projections.IcoEvaluacionProjection;
import co.com.datacom.reportes.dto.IcoExtendidoDTO;
import co.com.datacom.reportes.dto.IcoRadarDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IIcoRadarRepository extends JpaRepository<IcoEvaluacion, Long> {

    @Query(value = "select it.descripcion tema, ROUND(AVG(ida.calificacion),2) calificacion from ico_detalle_autoevaluacion ida \n" +
            "inner join ico_evaluacion ie on(ida.evaluacion_id = ie.id)\n" +
            "inner join ico_indicador ii on(ida.indicador_id = ii.id)\n" +
            "inner join ico_tema it on(ii.tema_id = it.id)\n" +
            "inner join jac j on(ie.jac_id = j.id)\n" +
            "inner join comunidad c on(j.comunidad_id = c.id)\n" +
            "inner join municipio m on(c.municipio_id = m.id)\n" +
            "inner join departamento d on(m.departamento_id = d.id)\n" +
            "where ie.tipo_estudio_id = :estudio\n" +
            "GROUP BY it.descripcion",
            nativeQuery=true)
    List<IcoRadarDTO> icoNacionalRadar(@Param("estudio") Long estudio);

    @Query(value = "select it.descripcion tema, ROUND(AVG(ida.calificacion),2) calificacion from ico_detalle_autoevaluacion ida \n" +
            "inner join ico_evaluacion ie on(ida.evaluacion_id = ie.id)\n" +
            "inner join ico_indicador ii on(ida.indicador_id = ii.id)\n" +
            "inner join ico_tema it on(ii.tema_id = it.id)\n" +
            "inner join jac j on(ie.jac_id = j.id)\n" +
            "inner join comunidad c on(j.comunidad_id = c.id)\n" +
            "inner join municipio m on(c.municipio_id = m.id)\n" +
            "inner join departamento d on(m.departamento_id = d.id)\n" +
            "where d.id = :filter and ie.tipo_estudio_id = :estudio\n" +
            "GROUP BY it.descripcion",
            nativeQuery=true)
    List<IcoRadarDTO> icosPorDepartamentosRadar(@Param("filter") Long filter, @Param("estudio") Long estudio);

    @Query(value = "select d.nombreDepartamento departamento\n" +
            ", m.nombreMunicipio municipio\n" +
            ", c.nombre_comunidad comunidad\n" +
            ", j.nombre jac\n" +
            ", ie.descripcion evaluacion\n" +
            ", ia.descripcion area\n" +
            ", is2.descripcion subarea\n" +
            ", it.descripcion tema\n" +
            ", ii.descripcion indicador\n" +
            ", ida.calificacion\n" +
            ",ida.descripcion_calificacion descripcion from ico_detalle_autoevaluacion ida \n" +
            "inner join ico_evaluacion ie on(ida.evaluacion_id = ie.id)\n" +
            "inner join ico_indicador ii on(ida.indicador_id = ii.id)\n" +
            "inner join ico_tema it on(ii.tema_id = it.id)\n" +
            "inner join ico_subarea is2 on(is2.id = it.subarea_id)\n" +
            "inner join ico_area ia on(ia.id = is2.area_id)\n" +
            "inner join jac j on(ie.jac_id = j.id)\n" +
            "inner join comunidad c on(j.comunidad_id = c.id)\n" +
            "inner join municipio m on(c.municipio_id = m.id)\n" +
            "inner join departamento d on(m.departamento_id = d.id)\n" +
            "where d.id = :filter and ie.tipo_estudio_id = :estudio\n" +
            "order by j.nombre asc",
            nativeQuery=true)
    List<IcoExtendidoDTO> icosPorDepartamentosExtendidoExcel(@Param("filter") Long filter, @Param("estudio") Long estudio);

    @Query(value = "select it.descripcion tema, ROUND(AVG(ida.calificacion),2) calificacion from ico_detalle_autoevaluacion ida \n" +
            "inner join ico_evaluacion ie on(ida.evaluacion_id = ie.id)\n" +
            "inner join ico_indicador ii on(ida.indicador_id = ii.id)\n" +
            "inner join ico_tema it on(ii.tema_id = it.id)\n" +
            "inner join jac j on(ie.jac_id = j.id)\n" +
            "inner join comunidad c on(j.comunidad_id = c.id)\n" +
            "inner join municipio m on(c.municipio_id = m.id)\n" +
            "inner join departamento d on(m.departamento_id = d.id)\n" +
            "where m.id = :filter AND ie.tipo_estudio_id = :estudio\n" +
            "GROUP BY it.descripcion ",
            nativeQuery=true)
    List<IcoRadarDTO> icosPorMunicipiosRadar(@Param("filter") Long filter, @Param("estudio") Long estudio);

    @Query(value = "select it.descripcion tema, ROUND(AVG(ida.calificacion),2) calificacion from ico_detalle_autoevaluacion ida \n" +
            "inner join ico_evaluacion ie on(ida.evaluacion_id = ie.id)\n" +
            "inner join ico_indicador ii on(ida.indicador_id = ii.id)\n" +
            "inner join ico_tema it on(ii.tema_id = it.id)\n" +
            "inner join jac j on(ie.jac_id = j.id)\n" +
            "inner join comunidad c on(j.comunidad_id = c.id)\n" +
            "inner join municipio m on(c.municipio_id = m.id)\n" +
            "inner join departamento d on(m.departamento_id = d.id)\n" +
            "where d.id = :filter and ie.tipo_estudio_id = :estudio\n" +
            "GROUP BY it.descripcion",
            nativeQuery=true)
    List<IcoRadarDTO> icosPorComunidadRadar(@Param("filter") Long filter, @Param("estudio") Long estudio);


}
