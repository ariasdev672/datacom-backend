package co.com.datacom.infrastructure.drivenAdapter.jpa.supportrequest;

import co.com.datacom.domain.models.supportrequest.Attachment;
import co.com.datacom.domain.models.supportrequest.SupportRequest;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supportrequest.data.AttachmentData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supportrequest.data.SupportRequestData;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Collectors;

/**
 * Mapper entre entidades JPA y modelos de dominio para solicitudes de soporte.
 * Garantiza la separación entre la capa de infraestructura y el dominio.
 */
@Component
public class SupportRequestMapper {

    public SupportRequestData toData(SupportRequest domain) {
        SupportRequestData data = SupportRequestData.builder()
                .id(domain.getId())
                .name(domain.getName())
                .email(domain.getEmail())
                .phone(domain.getPhone())
                .type(domain.getType())
                .subject(domain.getSubject())
                .description(domain.getDescription())
                .date(domain.getDate())
                .status(domain.getStatus())
                .createdAt(domain.getCreatedAt())
                .attachments(new ArrayList<>())
                .build();

        if (domain.getAttachments() != null) {
            domain.getAttachments().forEach(att -> {
                AttachmentData attData = toAttachmentData(att);
                attData.setSupportRequest(data);
                data.getAttachments().add(attData);
            });
        }

        return data;
    }

    public SupportRequest toDomain(SupportRequestData data) {
        return SupportRequest.builder()
                .id(data.getId())
                .name(data.getName())
                .email(data.getEmail())
                .phone(data.getPhone())
                .type(data.getType())
                .subject(data.getSubject())
                .description(data.getDescription())
                .date(data.getDate())
                .status(data.getStatus())
                .createdAt(data.getCreatedAt())
                .attachments(data.getAttachments() != null
                        ? data.getAttachments().stream()
                                .map(this::toAttachmentDomain)
                                .collect(Collectors.toList())
                        : Collections.emptyList())
                .build();
    }

    public AttachmentData toAttachmentData(Attachment domain) {
        return AttachmentData.builder()
                .id(domain.getId())
                .fileName(domain.getFileName())
                .fileUrl(domain.getFileUrl())
                .fileSize(domain.getFileSize())
                .contentType(domain.getContentType())
                .createdAt(domain.getCreatedAt())
                .build();
    }

    public Attachment toAttachmentDomain(AttachmentData data) {
        return Attachment.builder()
                .id(data.getId())
                .fileName(data.getFileName())
                .fileUrl(data.getFileUrl())
                .fileSize(data.getFileSize())
                .contentType(data.getContentType())
                .createdAt(data.getCreatedAt())
                .build();
    }
}
