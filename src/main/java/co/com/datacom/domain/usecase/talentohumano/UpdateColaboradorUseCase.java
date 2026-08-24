package co.com.datacom.domain.usecase.talentohumano;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.talentohumano.Colaborador;
import co.com.datacom.domain.models.talentohumano.gateway.ColaboradorRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Calendar;
import java.util.Optional;

@RequiredArgsConstructor
public class UpdateColaboradorUseCase {
    private static final Logger log = LoggerFactory.getLogger(UpdateColaboradorUseCase.class);
    private final ColaboradorRepository repository;

    public Optional<Colaborador> execute(String id, Colaborador updates) {
        if (id == null || id.trim().isEmpty()) {
            return Optional.empty();
        }
        Optional<Colaborador> existingOpt = repository.findById(id);
        if (!existingOpt.isPresent()) {
            log.warn("Colaborador no encontrado para actualizar: id={}", id);
            return Optional.empty();
        }

        Colaborador existing = existingOpt.get();
        merge(existing, updates);
        existing.setUpdatedAt(Calendar.getInstance());

        Colaborador saved = repository.save(existing);
        log.info("Colaborador actualizado: id={}", saved.getId());
        return Optional.of(saved);
    }

    private void merge(Colaborador target, Colaborador source) {
        if (source.getNombreCompleto() != null) {
            target.setNombreCompleto(source.getNombreCompleto());
        }
        if (source.getTipoDocumento() != null) {
            target.setTipoDocumento(source.getTipoDocumento());
        }
        if (source.getNumeroDocumento() != null) {
            target.setNumeroDocumento(source.getNumeroDocumento());
        }
        if (source.getFechaNacimiento() != null) {
            target.setFechaNacimiento(source.getFechaNacimiento());
        }
        if (source.getGenero() != null) {
            target.setGenero(source.getGenero());
        }
        if (source.getNacionalidad() != null) {
            target.setNacionalidad(source.getNacionalidad());
        }
        if (source.getTelefono() != null) {
            target.setTelefono(source.getTelefono());
        }
        if (source.getCorreoElectronico() != null) {
            target.setCorreoElectronico(source.getCorreoElectronico());
        }
        if (source.getDireccionResidencia() != null) {
            target.setDireccionResidencia(source.getDireccionResidencia());
        }
        if (source.getFechaIngreso() != null) {
            target.setFechaIngreso(source.getFechaIngreso());
        }
        if (source.getTipoContrato() != null) {
            target.setTipoContrato(source.getTipoContrato());
        }
        if (source.getSalario() != null) {
            target.setSalario(source.getSalario());
        }
        if (source.getEstado() != null) {
            target.setEstado(source.getEstado());
        }
        if (source.getNivelEducativo() != null) {
            target.setNivelEducativo(source.getNivelEducativo());
        }
        if (source.getProfesion() != null) {
            target.setProfesion(source.getProfesion());
        }
        if (source.getExperienciaLaboral() != null) {
            target.setExperienciaLaboral(source.getExperienciaLaboral());
        }
        if (source.getUrlCertificadoPdf() != null) {
            target.setUrlCertificadoPdf(source.getUrlCertificadoPdf());
        }
        if (source.getEps() != null) {
            target.setEps(source.getEps());
        }
        if (source.getFondoPension() != null) {
            target.setFondoPension(source.getFondoPension());
        }
        if (source.getArl() != null) {
            target.setArl(source.getArl());
        }

        validateColaborador(target);
    }

    private void validateColaborador(Colaborador c) {
        if (c.getNombreCompleto() == null || c.getNombreCompleto().trim().isEmpty()) {
            throw BusinessException.Type.INVALID_COLABORADOR_NOMBRE.build();
        }
        if (c.getNumeroDocumento() == null || c.getNumeroDocumento().trim().isEmpty()) {
            throw BusinessException.Type.INVALID_COLABORADOR_DOCUMENTO.build();
        }
        if (c.getCorreoElectronico() == null || !c.getCorreoElectronico().contains("@")) {
            throw BusinessException.Type.INVALID_COLABORADOR_CORREO.build();
        }
    }
}
