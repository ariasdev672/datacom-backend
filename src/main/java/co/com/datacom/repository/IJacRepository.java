package co.com.datacom.repository;

import co.com.datacom.projections.JacProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Jac;

import java.util.List;

@Repository
public interface IJacRepository extends JpaRepository<Jac, Long> {

    @Query(value = "select \n" +
            "    j.id,\n" +
            "    j.no_rut rut,\n" +
            "    CONCAT(m.nombreMunicipio , \" - \", c.nombre_comunidad) ubicacion,\n" +
            "    j.nombre jac,\n" +
            "    j.representante_legal presidente,\n" +
            "    j.celular,\n" +
            "    j.usuario_actualizacion usuario,\n" +
            "    j.fecha_actualizacion fecha\n" +
            "    from jac j\n" +
            "    left join comunidad c on (j.comunidad_id = c.id)\n" +
            "    left join municipio m on (c.municipio_id = m.id)\n" +
            "    where j.nombre LIKE %:filter% or j.usuario_creacion LIKE %:filter% or c.nombre_comunidad LIKE %:filter% or m.nombreMunicipio LIKE %:filter%\n" +
            "    order by j.id desc",
            countQuery = "select \n" +
                    "    count(*)\n" +
                    "    from jac j\n" +
                    "    left join comunidad c on (j.comunidad_id = c.id)\n" +
                    "    left join municipio m on (c.municipio_id = m.id)\n" +
                    "    where j.nombre LIKE %:filter% or c.nombre_comunidad LIKE %:filter% or m.nombreMunicipio LIKE %:filter%",
            nativeQuery=true)
    Page<JacProjection> listarJacs(@Param("filter") String filter, Pageable pageable);

}
