package co.com.datacom.domain.models.supportrequest.gateway;

import co.com.datacom.domain.models.supportrequest.Attachment;
import co.com.datacom.domain.models.supportrequest.SupportRequest;
import co.com.datacom.domain.models.supportrequest.enums.EstadoTicket;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida (gateway) para la persistencia de solicitudes de soporte.
 * Define el contrato que debe cumplir cualquier adaptador de infraestructura
 * para almacenar y consultar solicitudes.
 */
public interface SupportRequestRepository {
    SupportRequest save(SupportRequest request);
    Optional<SupportRequest> findById(Long id);
    List<SupportRequest> findAll(EstadoTicket status, String email);
    List<Attachment> saveAttachments(Long supportId, List<Attachment> attachments);
}
