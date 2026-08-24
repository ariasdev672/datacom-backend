package co.com.datacom.domain.usecase.colaboradorpermiso;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import co.com.datacom.domain.models.department.Department;
import co.com.datacom.domain.models.department.gateway.DepartmentRepository;
import co.com.datacom.domain.models.talentohumano.Colaborador;
import co.com.datacom.domain.models.talentohumano.gateway.ColaboradorRepository;
import co.com.datacom.dto.colaboradorpermiso.ColaboradorPermisoResponseDto;
import co.com.datacom.dto.colaboradorpermiso.CreateColaboradorPermisoDto;
import co.com.datacom.dto.colaboradorpermiso.SesionColaboradorPermisoResponseDto;
import co.com.datacom.dto.colaboradorpermiso.UpdateSesionColaboradorPermisoDto;
import co.com.datacom.dto.colaboradorpermiso.VisibilidadRequestDto;
import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorpermiso.ColaboradorPermisoJpaRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorpermiso.ColaboradorVisibilidadJpaRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorpermiso.data.ColaboradorPermisoAsignacionData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorpermiso.data.ColaboradorVisibilidadData;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ColaboradorPermisoUseCase {

    private final ColaboradorPermisoJpaRepository repository;
    private final ColaboradorVisibilidadJpaRepository visibilidadRepository;
    private final ColaboradorRepository colaboradorRepository;
    private final DepartmentRepository departmentRepository;

    @Transactional
    public ColaboradorPermisoResponseDto createOrUpdate(CreateColaboradorPermisoDto dto) {
        validateAtLeastOnePermission(dto);

        String colaboradorId = dto.getColaboradorId().trim();
        Colaborador colaborador = colaboradorRepository.findById(colaboradorId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Colaborador no encontrado"));

        Department department = departmentRepository.findById(dto.getDepartamentoId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Departamento no encontrado"));

        ColaboradorPermisoAsignacionData entity = repository
                .findByColaboradorIdAndDepartamentoId(colaboradorId, dto.getDepartamentoId())
                .orElse(ColaboradorPermisoAsignacionData.builder()
                        .colaboradorId(colaboradorId)
                        .departamentoId(dto.getDepartamentoId())
                        .build());

        applyPermissions(entity, dto);
        entity.setUpdatedAt(LocalDateTime.now());
        entity = repository.save(entity);

        return toDto(entity, colaborador.getNombreCompleto(), department.getName());
    }

    @Transactional
    public ColaboradorPermisoResponseDto update(Long id, CreateColaboradorPermisoDto dto) {
        validateAtLeastOnePermission(dto);

        ColaboradorPermisoAsignacionData entity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Asignación de permisos no encontrada"));

        String colaboradorId = dto.getColaboradorId().trim();
        Colaborador colaborador = colaboradorRepository.findById(colaboradorId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Colaborador no encontrado"));

        Department department = departmentRepository.findById(dto.getDepartamentoId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Departamento no encontrado"));

        if (!entity.getColaboradorId().equals(colaboradorId)
                || !entity.getDepartamentoId().equals(dto.getDepartamentoId())) {
            repository.findByColaboradorIdAndDepartamentoId(colaboradorId, dto.getDepartamentoId())
                    .filter(existing -> !existing.getId().equals(id))
                    .ifPresent(existing -> {
                        throw new ResponseStatusException(
                                HttpStatus.CONFLICT,
                                "Ya existe una asignación para este colaborador y departamento");
                    });
        }

        entity.setColaboradorId(colaboradorId);
        entity.setDepartamentoId(dto.getDepartamentoId());
        applyPermissions(entity, dto);
        entity.setUpdatedAt(LocalDateTime.now());
        entity = repository.save(entity);

        return toDto(entity, colaborador.getNombreCompleto(), department.getName());
    }

    public ColaboradorPermisoResponseDto findById(Long id) {
        ColaboradorPermisoAsignacionData entity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Asignación de permisos no encontrada"));
        return enrichDto(entity);
    }

    public List<ColaboradorPermisoResponseDto> findAll() {
        return repository.findAll().stream()
                .map(this::enrichDto)
                .collect(Collectors.toList());
    }

    public List<ColaboradorPermisoResponseDto> findByColaboradorId(String colaboradorId) {
        return repository.findByColaboradorId(colaboradorId.trim()).stream()
                .map(this::enrichDto)
                .collect(Collectors.toList());
    }

    public List<ColaboradorPermisoResponseDto> findByDepartamentoId(Long departamentoId) {
        return repository.findByDepartamentoId(departamentoId).stream()
                .map(this::enrichDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public void saveVisibilidad(String username, VisibilidadRequestDto dto) {
        String normalizedUsername = normalizeUsername(username);
        String colaboradorId = resolveColaboradorIdFromUsername(normalizedUsername)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró un colaborador vinculado al usuario de sesión"));

        ColaboradorVisibilidadData entity = visibilidadRepository
                .findByColaboradorId(colaboradorId)
                .orElse(ColaboradorVisibilidadData.builder()
                        .colaboradorId(colaboradorId)
                        .build());

        entity.setVisibilidadCrearPlanAbastecimiento(dto.isVisibilidadCrearPlanAbastecimiento());
        entity.setVisibilidadSupplyPlanTable(dto.isVisibilidadSupplyPlanTable());
        entity.setVisibilidadCrearRubros(dto.isVisibilidadCrearRubros());
        entity.setVisibilidadBudgetCategoriasList(dto.isVisibilidadBudgetCategoriasList());
        entity.setVisibilidadCrearRequisicionFormView(dto.isVisibilidadCrearRequisicionFormView());
        entity.setVisibilidadRequisicionesListView(dto.isVisibilidadRequisicionesListView());
        entity.setUpdatedAt(LocalDateTime.now());
        visibilidadRepository.save(entity);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Asignación de permisos no encontrada");
        }
        repository.deleteById(id);
    }

    public SesionColaboradorPermisoResponseDto findBySessionUsername(String username) {
        String normalizedUsername = normalizeUsername(username);
        String colaboradorId = resolveColaboradorIdFromUsername(normalizedUsername)
                .orElse(null);

        String colaboradorNombre = null;
        if (colaboradorId != null) {
            colaboradorNombre = colaboradorRepository.findById(colaboradorId)
                    .map(Colaborador::getNombreCompleto)
                    .orElse(null);
        }

        List<ColaboradorPermisoResponseDto> asignaciones = colaboradorId == null
                ? List.of()
                : findByColaboradorId(colaboradorId);

        return SesionColaboradorPermisoResponseDto.builder()
                .username(normalizedUsername)
                .colaboradorId(colaboradorId)
                .colaboradorNombre(colaboradorNombre)
                .asignaciones(asignaciones)
                .build();
    }

    @Transactional
    public ColaboradorPermisoResponseDto createOrUpdateForSession(
            String username,
            UpdateSesionColaboradorPermisoDto dto) {
        String normalizedUsername = normalizeUsername(username);
        String colaboradorId = resolveColaboradorIdFromUsername(normalizedUsername)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró un colaborador vinculado al usuario de sesión"));

        CreateColaboradorPermisoDto payload = new CreateColaboradorPermisoDto();
        payload.setColaboradorId(colaboradorId);
        payload.setDepartamentoId(dto.getDepartamentoId());
        payload.setPermisoCompras(dto.isPermisoCompras());
        payload.setPermisoAprobaciones(dto.isPermisoAprobaciones());
        payload.setPermisoCreacionUsuarios(dto.isPermisoCreacionUsuarios());
        payload.setPermisoEliminacionUsuarios(dto.isPermisoEliminacionUsuarios());
        payload.setPermisoEliminacionCompras(dto.isPermisoEliminacionCompras());
        payload.setPermisoEliminacionSolicitudes(dto.isPermisoEliminacionSolicitudes());

        return createOrUpdate(payload);
    }

    private String normalizeUsername(String username) {
        if (username == null || username.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "No hay usuario autenticado en la sesión");
        }
        return username.trim();
    }

    private java.util.Optional<String> resolveColaboradorIdFromUsername(String username) {
        if (username == null || username.isBlank()) {
            return java.util.Optional.empty();
        }

        String normalizedUsername = username.trim().toLowerCase();
        return colaboradorRepository.findAll().stream()
                .filter(colaborador -> matchesSessionUsername(colaborador, normalizedUsername))
                .map(Colaborador::getId)
                .findFirst();
    }

    private boolean matchesSessionUsername(Colaborador colaborador, String normalizedUsername) {
        if (colaborador == null) {
            return false;
        }

        String collaboratorId = colaborador.getId() != null
                ? colaborador.getId().trim()
                : "";
        String documentNumber = colaborador.getNumeroDocumento() != null
                ? colaborador.getNumeroDocumento().trim()
                : "";
        String email = colaborador.getCorreoElectronico() != null
                ? colaborador.getCorreoElectronico().trim().toLowerCase()
                : "";

        if (!documentNumber.isEmpty()
                && documentNumber.toLowerCase().equals(normalizedUsername)) {
            return true;
        }
        if (!collaboratorId.isEmpty()
                && collaboratorId.toLowerCase().equals(normalizedUsername)) {
            return true;
        }
        if (!email.isEmpty() && email.equals(normalizedUsername)) {
            return true;
        }

        int atIndex = email.indexOf('@');
        return atIndex > 0 && email.substring(0, atIndex).equals(normalizedUsername);
    }

    private void validateAtLeastOnePermission(CreateColaboradorPermisoDto dto) {
        if (!dto.isPermisoCompras()
                && !dto.isPermisoAprobaciones()
                && !dto.isPermisoCreacionUsuarios()
                && !dto.isPermisoEliminacionUsuarios()
                && !dto.isPermisoEliminacionCompras()
                && !dto.isPermisoEliminacionSolicitudes()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Debe seleccionar al menos un permiso operativo");
        }
    }

    private void applyPermissions(
            ColaboradorPermisoAsignacionData entity,
            CreateColaboradorPermisoDto dto) {
        entity.setPermisoCompras(dto.isPermisoCompras());
        entity.setPermisoAprobaciones(dto.isPermisoAprobaciones());
        entity.setPermisoCreacionUsuarios(dto.isPermisoCreacionUsuarios());
        entity.setPermisoEliminacionUsuarios(dto.isPermisoEliminacionUsuarios());
        entity.setPermisoEliminacionCompras(dto.isPermisoEliminacionCompras());
        entity.setPermisoEliminacionSolicitudes(dto.isPermisoEliminacionSolicitudes());
    }

    private ColaboradorPermisoResponseDto enrichDto(ColaboradorPermisoAsignacionData entity) {
        String colaboradorNombre = colaboradorRepository.findById(entity.getColaboradorId())
                .map(Colaborador::getNombreCompleto)
                .orElse(null);
        String departamentoNombre = departmentRepository.findById(entity.getDepartamentoId())
                .map(Department::getName)
                .orElse(null);
        return toDto(entity, colaboradorNombre, departamentoNombre);
    }

    private ColaboradorPermisoResponseDto toDto(
            ColaboradorPermisoAsignacionData entity,
            String colaboradorNombre,
            String departamentoNombre) {
        return ColaboradorPermisoResponseDto.builder()
                .id(entity.getId())
                .colaboradorId(entity.getColaboradorId())
                .colaboradorNombre(colaboradorNombre)
                .departamentoId(entity.getDepartamentoId())
                .departamentoNombre(departamentoNombre)
                .permisoCompras(entity.isPermisoCompras())
                .permisoAprobaciones(entity.isPermisoAprobaciones())
                .permisoCreacionUsuarios(entity.isPermisoCreacionUsuarios())
                .permisoEliminacionUsuarios(entity.isPermisoEliminacionUsuarios())
                .permisoEliminacionCompras(entity.isPermisoEliminacionCompras())
                .permisoEliminacionSolicitudes(entity.isPermisoEliminacionSolicitudes())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
