package co.com.datacom.dto.supportrequest;

import co.com.datacom.domain.models.supportrequest.Attachment;
import co.com.datacom.domain.models.supportrequest.SupportRequest;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.stream.Collectors;

/**
 * Mapper entre DTOs y modelo de dominio para solicitudes de soporte.
 * Separa la representación externa (API) del modelo interno (dominio).
 */
@Component
public class SupportRequestDtoMapper {

    public SupportRequest toDomain(CreateSupportRequestDto dto) {
        return SupportRequest.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .type(dto.getType())
                .subject(dto.getSubject())
                .description(dto.getDescription())
                .date(dto.getDate())
                .build();
    }

    public SupportRequestResponseDto toResponse(SupportRequest domain) {
        return SupportRequestResponseDto.builder()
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
                .attachments(domain.getAttachments() != null
                        ? domain.getAttachments().stream()
                                .map(this::toAttachmentDto)
                                .collect(Collectors.toList())
                        : Collections.emptyList())
                .build();
    }

    private SupportRequestResponseDto.AttachmentDto toAttachmentDto(Attachment attachment) {
        return SupportRequestResponseDto.AttachmentDto.builder()
                .id(attachment.getId())
                .fileName(attachment.getFileName())
                .fileUrl(attachment.getFileUrl())
                .fileSize(attachment.getFileSize())
                .contentType(attachment.getContentType())
                .build();
    }
}
