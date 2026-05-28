package co.com.datacom.domain.models.supportrequest;

import lombok.*;

import java.time.LocalDateTime;

/**
 * Modelo de dominio para archivos adjuntos de una solicitud de soporte.
 * Almacena metadatos del archivo: nombre original, ruta en servidor,
 * tamaño y tipo MIME.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Attachment {
    private Long id;
    private String fileName;
    private String fileUrl;
    private Long fileSize;
    private String contentType;
    private LocalDateTime createdAt;
}
