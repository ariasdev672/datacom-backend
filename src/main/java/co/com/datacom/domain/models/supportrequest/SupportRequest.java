package co.com.datacom.domain.models.supportrequest;

import co.com.datacom.domain.models.supportrequest.enums.EstadoTicket;
import co.com.datacom.domain.models.supportrequest.enums.TipoSolicitud;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Modelo de dominio para una solicitud de soporte.
 * Representa la información del usuario, el tipo de incidencia,
 * la descripción del problema y los archivos adjuntos asociados.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupportRequest {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private TipoSolicitud type;
    private String subject;
    private String description;
    private LocalDate date;
    private EstadoTicket status;
    @Builder.Default
    private List<Attachment> attachments = new ArrayList<>();
    private LocalDateTime createdAt;
}
