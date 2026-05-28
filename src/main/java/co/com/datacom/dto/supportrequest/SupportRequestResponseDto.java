package co.com.datacom.dto.supportrequest;

import co.com.datacom.domain.models.supportrequest.enums.EstadoTicket;
import co.com.datacom.domain.models.supportrequest.enums.TipoSolicitud;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO de salida con la información completa de una solicitud de soporte,
 * incluyendo el estado del ticket y los archivos adjuntos.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupportRequestResponseDto {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private TipoSolicitud type;
    private String subject;
    private String description;
    private LocalDate date;
    private EstadoTicket status;
    private List<AttachmentDto> attachments;
    private LocalDateTime createdAt;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AttachmentDto {
        private Long id;
        private String fileName;
        private String fileUrl;
        private Long fileSize;
        private String contentType;
    }
}
