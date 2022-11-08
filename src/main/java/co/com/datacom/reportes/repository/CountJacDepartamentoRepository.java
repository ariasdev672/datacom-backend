package co.com.datacom.reportes.repository;

import co.com.datacom.entity.IcoEvaluacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CountJacDepartamentoRepository extends JpaRepository<IcoEvaluacion, Long> {
    @Query(value = "select COUNT(j.id)  from ico_evaluacion ie \n" +
            "inner join jac j on(ie.jac_id = j.id) \n" +
            "inner join comunidad c on(c.id = j.comunidad_id)\n" +
            "inner join municipio m on(m.id = c.municipio_id)\n" +
            "inner join departamento d on(d.id = m.departamento_id)\n" +
            "where d.id = :filter AND ie.tipo_estudio_id = :estudio",
            nativeQuery=true)
    Integer countJacDepartamento(@Param("filter") Long filter, @Param("estudio") Long estudio);
}
