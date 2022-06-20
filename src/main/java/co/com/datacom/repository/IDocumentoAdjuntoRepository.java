package co.com.datacom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.DocumentoAdjunto;

@Repository
public interface IDocumentoAdjuntoRepository extends JpaRepository<DocumentoAdjunto, Long> {

}
