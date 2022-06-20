package co.com.datacom.service;

import co.com.datacom.entity.Jac;
import co.com.datacom.projections.EncuestaProjection;
import co.com.datacom.projections.JacProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IJacService extends IGenericoService<Jac> {

    Page<JacProjection> listarJacs(String filter, Pageable pageable);

}
