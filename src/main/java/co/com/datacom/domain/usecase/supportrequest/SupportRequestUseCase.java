package co.com.datacom.domain.usecase.supportrequest;

import co.com.datacom.domain.models.supportrequest.Attachment;
import co.com.datacom.domain.models.supportrequest.SupportRequest;
import co.com.datacom.domain.models.supportrequest.enums.EstadoTicket;
import co.com.datacom.domain.models.supportrequest.gateway.SupportRequestRepository;
import co.com.datacom.exceptions.InvalidRequestServiceException;
import co.com.datacom.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

/**
 * Caso de uso principal para gestión de solicitudes de soporte.
 * Orquesta la creación, consulta, actualización de estado y
 * gestión de archivos adjuntos.
 *
 * Precaución ética: los archivos adjuntos pueden contener
 * información sensible del usuario. Se valida tipo y tamaño
 * para proteger la integridad del sistema y del usuario.
 */
@Service
@RequiredArgsConstructor
public class SupportRequestUseCase {

    private final SupportRequestRepository repository;

    @org.springframework.beans.factory.annotation.Value("${datacom.support.upload-dir:uploads/support}")
    private String uploadBaseDir;

    @org.springframework.beans.factory.annotation.Value("${datacom.support.max-file-size:5242880}")
    private long maxFileSize;

    @org.springframework.beans.factory.annotation.Value("${datacom.support.max-attachments-per-request:5}")
    private int maxAttachments;

    @org.springframework.beans.factory.annotation.Value("${datacom.support.allowed-extensions:jpg,jpeg,png,pdf,docx}")
    private String allowedExtensionsStr;

    private Set<String> getAllowedExtensions() {
        return new HashSet<>(Arrays.asList(allowedExtensionsStr.split(",")));
    }

    public SupportRequest create(SupportRequest request) {
        request.setStatus(EstadoTicket.PENDIENTE);
        return repository.save(request);
    }

    public List<SupportRequest> findAll(EstadoTicket status, String email) {
        return repository.findAll(status, email);
    }

    public SupportRequest findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Solicitud de soporte no encontrada con ID: " + id));
    }

    public SupportRequest updateStatus(Long id, EstadoTicket status) {
        SupportRequest existing = findById(id);
        existing.setStatus(status);
        return repository.save(existing);
    }

    /**
     * Sube archivos adjuntos a una solicitud existente.
     * Valida extensiones permitidas, tamaño máximo por archivo y
     * cantidad máxima de adjuntos por solicitud.
     */
    public List<Attachment> uploadAttachments(Long supportId, MultipartFile[] files) {
        SupportRequest existing = findById(supportId);

        int currentCount = existing.getAttachments() != null ? existing.getAttachments().size() : 0;
        if (currentCount + files.length > maxAttachments) {
            throw new InvalidRequestServiceException(
                    "Máximo " + maxAttachments + " archivos por solicitud. Actualmente hay " + currentCount + ".");
        }

        List<Attachment> attachments = new ArrayList<>();
        Path uploadDir = Paths.get(uploadBaseDir, String.valueOf(supportId)).toAbsolutePath().normalize();

        try {
            Files.createDirectories(uploadDir);
        } catch (IOException e) {
            throw new InvalidRequestServiceException("Error al crear directorio de carga en " + uploadDir + ": " + e.getMessage());
        }

        for (MultipartFile file : files) {
            validateFile(file);

            String originalName = file.getOriginalFilename();
            String extension = getFileExtension(originalName);
            String storedName = UUID.randomUUID() + "." + extension;
            Path filePath = uploadDir.resolve(storedName);

            try {
                Files.copy(file.getInputStream(), filePath, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e) {
                throw new InvalidRequestServiceException("Error al guardar archivo '" + originalName + "' en " + filePath + ": " + e.getMessage());
            }

            attachments.add(Attachment.builder()
                    .fileName(originalName)
                    .fileUrl(uploadBaseDir + "/" + supportId + "/" + storedName)
                    .fileSize(file.getSize())
                    .contentType(file.getContentType())
                    .build());
        }

        return repository.saveAttachments(supportId, attachments);
    }

    private void validateFile(MultipartFile file) {
        if (file.isEmpty()) {
            throw new InvalidRequestServiceException("El archivo está vacío.");
        }
        if (file.getSize() > maxFileSize) {
            throw new InvalidRequestServiceException(
                    "El archivo '" + file.getOriginalFilename() + "' excede el tamaño máximo permitido.");
        }
        String extension = getFileExtension(file.getOriginalFilename());
        if (!getAllowedExtensions().contains(extension.toLowerCase())) {
            throw new InvalidRequestServiceException(
                    "Tipo de archivo no permitido: ." + extension + ". Formatos aceptados: " + allowedExtensionsStr);
        }
    }

    private String getFileExtension(String filename) {
        if (filename == null || !filename.contains(".")) {
            return "";
        }
        return filename.substring(filename.lastIndexOf('.') + 1);
    }
}
