package co.com.datacom.infrastructure.drivenAdapter.jpa.supportrequest;

import co.com.datacom.domain.models.supportrequest.Attachment;
import co.com.datacom.domain.models.supportrequest.SupportRequest;
import co.com.datacom.domain.models.supportrequest.enums.EstadoTicket;
import co.com.datacom.domain.models.supportrequest.gateway.SupportRequestRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supportrequest.data.AttachmentData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supportrequest.data.SupportRequestData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adaptador de infraestructura que implementa el puerto SupportRequestRepository.
 * Conecta el dominio con la persistencia JPA/Hibernate.
 */
@Repository
@RequiredArgsConstructor
public class SupportRequestRepositoryAdapter implements SupportRequestRepository {

    private final SupportRequestJpaRepository jpaRepository;
    private final SupportRequestMapper mapper;

    @Override
    public SupportRequest save(SupportRequest request) {
        SupportRequestData data = mapper.toData(request);
        return mapper.toDomain(jpaRepository.save(data));
    }

    @Override
    public Optional<SupportRequest> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<SupportRequest> findAll(EstadoTicket status, String email) {
        String statusStr = status != null ? status.name() : null;
        return jpaRepository.findAllByFilters(statusStr, email).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Attachment> saveAttachments(Long supportId, List<Attachment> attachments) {
        SupportRequestData parentData = jpaRepository.findById(supportId)
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada con ID: " + supportId));

        List<AttachmentData> attachmentDataList = attachments.stream()
                .map(att -> {
                    AttachmentData data = mapper.toAttachmentData(att);
                    data.setSupportRequest(parentData);
                    return data;
                })
                .collect(Collectors.toList());

        parentData.getAttachments().addAll(attachmentDataList);
        SupportRequestData saved = jpaRepository.save(parentData);

        // Return only newly added attachments
        return saved.getAttachments().stream()
                .skip(saved.getAttachments().size() - attachments.size())
                .map(mapper::toAttachmentDomain)
                .collect(Collectors.toList());
    }
}
