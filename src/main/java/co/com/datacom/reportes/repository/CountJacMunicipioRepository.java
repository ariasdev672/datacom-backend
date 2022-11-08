package co.com.datacom.reportes.repository;

import co.com.datacom.entity.IcoEvaluacion;
import co.com.datacom.reportes.dto.IcoRadarDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CountJacMunicipioRepository extends JpaRepository<IcoEvaluacion, Long> {
    @Query(value = "select COUNT(j.id)  from ico_evaluacion ie \n" +
            "inner join jac j on(ie.jac_id = j.id) \n" +
            "inner join comunidad c on(c.id = j.comunidad_id)\n" +
            "inner join municipio m on(m.id = c.municipio_id)\n" +
            "where m.id = :filter AND ie.tipo_estudio_id = :estudio",
            nativeQuery=true)
    Integer countJacMunicipio(@Param("filter") Long filter, @Param("estudio") Long estudio);
}
