package co.com.datacom.infrastructure.entryPoint.web.talentohumano;

import co.com.datacom.domain.models.talentohumano.Colaborador;
import co.com.datacom.domain.usecase.talentohumano.CreateColaboradorUseCase;
import co.com.datacom.domain.usecase.talentohumano.DeleteColaboradorUseCase;
import co.com.datacom.domain.usecase.talentohumano.GetAllColaboradoresUseCase;
import co.com.datacom.domain.usecase.talentohumano.UpdateColaboradorUseCase;
import co.com.datacom.infrastructure.entryPoint.web.talentohumano.dto.ColaboradorDTO;
import co.com.datacom.infrastructure.entryPoint.web.talentohumano.dto.ColaboradorRegistroDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Calendar;
import java.util.List;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/colaboradores")
@RequiredArgsConstructor
@Slf4j
public class TalentoHumanoController {
    private final CreateColaboradorUseCase createColaboradorUseCase;
    private final GetAllColaboradoresUseCase getAllColaboradoresUseCase;
    private final DeleteColaboradorUseCase deleteColaboradorUseCase;
    private final UpdateColaboradorUseCase updateColaboradorUseCase;

    @GetMapping
    public ResponseEntity<List<ColaboradorDTO>> getAll() {
        List<Colaborador> collaborators = getAllColaboradoresUseCase.execute();
        List<ColaboradorDTO> dtos = collaborators.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<ColaboradorDTO> create(@RequestBody ColaboradorDTO dto) {
        log.info("Recibida petición para registrar colaborador: {}", dto.getNombreCompleto());
        log.info("DTO completo recibido: {}", dto);
        
        Colaborador domain = toDomain(dto);
        Colaborador saved = createColaboradorUseCase.execute(domain);
        
        return new ResponseEntity<>(toDTO(saved), HttpStatus.CREATED);
    }

    @PostMapping("/registro")
    public ResponseEntity<ColaboradorDTO> registro(@RequestBody ColaboradorRegistroDTO dto) {
        log.info("Recibida petición de registro anidado para colaborador: {} {}", 
                dto.getInformacionBasica().getNombres(), dto.getInformacionBasica().getApellidos());
        
        Colaborador domain = fromRegistroDTO(dto);
        Colaborador saved = createColaboradorUseCase.execute(domain);
        
        return new ResponseEntity<>(toDTO(saved), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ColaboradorDTO> update(
            @PathVariable String id,
            @RequestBody ColaboradorDTO dto) {
        log.info("Actualizando colaborador id={}", id);
        Colaborador updates = toDomain(dto);
        Optional<Colaborador> updated = updateColaboradorUseCase.execute(id, updates);
        if (!updated.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(toDTO(updated.get()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        boolean deleted = deleteColaboradorUseCase.execute(id);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    private Colaborador fromRegistroDTO(ColaboradorRegistroDTO dto) {
        Colaborador c = new Colaborador();
        
        if (dto.getInformacionBasica() != null) {
            c.setTipoDocumento(dto.getInformacionBasica().getTipoDocumento());
            c.setNumeroDocumento(dto.getInformacionBasica().getNumeroDocumento());
            c.setNombreCompleto(dto.getInformacionBasica().getNombres() + " " + dto.getInformacionBasica().getApellidos());
            c.setFechaNacimiento(parseDate(dto.getInformacionBasica().getFechaNacimiento()));
            c.setGenero(dto.getInformacionBasica().getGenero());
        }
        
        if (dto.getContacto() != null) {
            c.setTelefono(dto.getContacto().getTelefono());
            c.setCorreoElectronico(dto.getContacto().getEmail());
            c.setDireccionResidencia(dto.getContacto().getDireccion() + ", " + dto.getContacto().getCiudad());
        }
        
        if (dto.getInformacionLaboral() != null) {
            c.setFechaIngreso(parseDate(dto.getInformacionLaboral().getFechaIngreso()));
            c.setTipoContrato(dto.getInformacionLaboral().getTipoContrato());
            c.setSalario(dto.getInformacionLaboral().getSalario());
            c.setEstado(dto.getInformacionLaboral().getEstado());
        }
        
        return c;
    }

    // Manual mapping for demo/simplicity
    private Colaborador toDomain(ColaboradorDTO dto) {
        Colaborador c = new Colaborador();
        c.setNombreCompleto(dto.getNombreCompleto());
        c.setTipoDocumento(dto.getTipoDocumento());
        c.setNumeroDocumento(dto.getNumeroDocumento());
        c.setFechaNacimiento(parseDate(dto.getFechaNacimiento()));
        c.setGenero(dto.getGenero());
        c.setNacionalidad(dto.getNacionalidad());
        c.setTelefono(dto.getTelefono());
        c.setCorreoElectronico(dto.getCorreoElectronico());
        c.setDireccionResidencia(dto.getDireccionResidencia());
        c.setFechaIngreso(parseDate(dto.getFechaIngreso()));
        c.setTipoContrato(dto.getTipoContrato());
        c.setSalario(dto.getSalario());
        c.setEstado(dto.getEstado());
        c.setNivelEducativo(dto.getNivelEducativo());
        c.setProfesion(dto.getProfesion());
        c.setExperienciaLaboral(dto.getExperienciaLaboral());
        c.setUrlCertificadoPdf(dto.getUrlCertificadoPdf());
        c.setEps(dto.getEps());
        c.setFondoPension(dto.getFondoPension());
        c.setArl(dto.getArl());
        return c;
    }

    private ColaboradorDTO toDTO(Colaborador domain) {
        return ColaboradorDTO.builder()
                .id(domain.getId())
                .nombreCompleto(domain.getNombreCompleto())
                .tipoDocumento(domain.getTipoDocumento())
                .numeroDocumento(domain.getNumeroDocumento())
                .fechaNacimiento(formatDate(domain.getFechaNacimiento()))
                .genero(domain.getGenero())
                .nacionalidad(domain.getNacionalidad())
                .telefono(domain.getTelefono())
                .correoElectronico(domain.getCorreoElectronico())
                .direccionResidencia(domain.getDireccionResidencia())
                .fechaIngreso(formatDate(domain.getFechaIngreso()))
                .tipoContrato(domain.getTipoContrato())
                .salario(domain.getSalario())
                .estado(domain.getEstado())
                .nivelEducativo(domain.getNivelEducativo())
                .profesion(domain.getProfesion())
                .experienciaLaboral(domain.getExperienciaLaboral())
                .urlCertificadoPdf(domain.getUrlCertificadoPdf())
                .eps(domain.getEps())
                .fondoPension(domain.getFondoPension())
                .arl(domain.getArl())
                .build();
    }

    private String formatDate(Calendar cal) {
        if (cal == null) return null;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(cal.getTime());
    }

    private Calendar parseDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) return null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date date = sdf.parse(dateStr);
            Calendar cal = Calendar.getInstance();
            cal.setTime(date);
            return cal;
        } catch (Exception e) {
            log.warn("Error parseando fecha: {}", dateStr);
            return null;
        }
    }
}
