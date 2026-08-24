package co.com.datacom.domain.usecase.colaboradorasignacion;

import java.time.LocalDateTime;
import java.util.ArrayList;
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
import co.com.datacom.dto.colaboradorasignacion.AsignacionRequestDto;
import co.com.datacom.dto.colaboradorasignacion.AsignacionResponseDto;
import co.com.datacom.dto.colaboradorasignacion.AsignacionResponseDto.AreaAsignadaDto;
import co.com.datacom.dto.colaboradorasignacion.ColaboradorAsignadoDto;
import co.com.datacom.dto.colaboradorasignacion.VisibilidadPermisosRequestDto;
import co.com.datacom.dto.colaboradorasignacion.VisibilidadPermisosResponseDto;
import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorasignacion.ColaboradorAsignacionJpaRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorpermiso.ColaboradorVisibilidadJpaRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorpermiso.data.ColaboradorVisibilidadData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorasignacion.data.ColaboradorAsignacionData;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ColaboradorAsignacionUseCase {

    private final ColaboradorAsignacionJpaRepository repository;
    private final ColaboradorVisibilidadJpaRepository visibilidadRepository;
    private final ColaboradorRepository colaboradorRepository;
    private final DepartmentRepository departmentRepository;

    @Transactional
    public AsignacionResponseDto asignar(AsignacionRequestDto dto) {
        String colaboradorId = dto.getColaboradorId().trim();

        Colaborador colaborador = colaboradorRepository.findById(colaboradorId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Colaborador no encontrado"));

        for (Long depId : dto.getDepartamentoIds()) {
            departmentRepository.findById(depId)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Departamento no encontrado: " + depId));
        }

        repository.deleteByColaboradorId(colaboradorId);

        List<ColaboradorAsignacionData> entities = new ArrayList<>();
        for (Long depId : dto.getDepartamentoIds()) {
            ColaboradorAsignacionData entity = ColaboradorAsignacionData.builder()
                    .colaboradorId(colaboradorId)
                    .departamentoId(depId)
                    .build();
            entities.add(entity);
        }

        List<ColaboradorAsignacionData> saved = repository.saveAll(entities);

        List<AreaAsignadaDto> areas = saved.stream()
                .map(e -> {
                    String nombre = departmentRepository.findById(e.getDepartamentoId())
                            .map(Department::getName)
                            .orElse(null);
                    return AreaAsignadaDto.builder()
                            .departamentoId(e.getDepartamentoId())
                            .departamentoNombre(nombre)
                            .build();
                })
                .collect(Collectors.toList());

        LocalDateTime now = saved.isEmpty() ? LocalDateTime.now() : saved.get(0).getCreatedAt();

        return AsignacionResponseDto.builder()
                .colaboradorId(colaboradorId)
                .colaboradorNombre(colaborador.getNombreCompleto())
                .areas(areas)
                .createdAt(now)
                .updatedAt(now)
                .build();
    }

    @Transactional
    public void guardarVisibilidad(VisibilidadPermisosRequestDto dto) {
        String colaboradorId = dto.getColaboradorId() != null ? dto.getColaboradorId().trim() : null;
        String usuarioId = dto.getUsuarioId() != null ? dto.getUsuarioId().trim() : null;

        if (colaboradorId != null) {
            colaboradorRepository.findById(colaboradorId)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Colaborador no encontrado"));
        }

        ColaboradorVisibilidadData entity = null;
        if (colaboradorId != null) {
            entity = visibilidadRepository.findByColaboradorId(colaboradorId).orElse(null);
        }
        if (entity == null && usuarioId != null) {
            entity = visibilidadRepository.findByUsuarioId(usuarioId).orElse(null);
        }
        if (entity == null) {
            entity = ColaboradorVisibilidadData.builder()
                    .colaboradorId(colaboradorId)
                    .usuarioId(usuarioId)
                    .build();
        } else {
            if (colaboradorId != null) entity.setColaboradorId(colaboradorId);
            if (usuarioId != null) entity.setUsuarioId(usuarioId);
        }

        entity.setVisibilidadCrearPlanAbastecimiento(dto.isVisibilidadCrearPlanAbastecimiento());
        entity.setVisibilidadSupplyPlanTable(dto.isVisibilidadSupplyPlanTable());
        entity.setVisibilidadCrearRubros(dto.isVisibilidadCrearRubros());
        entity.setVisibilidadBudgetCategoriasList(dto.isVisibilidadBudgetCategoriasList());
        entity.setVisibilidadCrearRequisicionFormView(dto.isVisibilidadCrearRequisicionFormView());
        entity.setVisibilidadRequisicionesListView(dto.isVisibilidadRequisicionesListView());
        entity.setUpdatedAt(java.time.LocalDateTime.now());

        visibilidadRepository.save(entity);
    }

    public VisibilidadPermisosResponseDto obtenerVisibilidad(String colaboradorId, String usuarioId) {
        if (colaboradorId != null && !colaboradorId.isBlank()) {
            String id = colaboradorId.trim();
            return visibilidadRepository.findByColaboradorId(id)
                    .map(entity -> buildVisibilidadResponse(entity))
                    .orElse(VisibilidadPermisosResponseDto.builder()
                            .colaboradorId(id)
                            .visibilidadCrearPlanAbastecimiento(false)
                            .visibilidadSupplyPlanTable(false)
                            .visibilidadCrearRubros(false)
                            .visibilidadBudgetCategoriasList(false)
                            .visibilidadCrearRequisicionFormView(false)
                            .visibilidadRequisicionesListView(false)
                            .build());
        }
        if (usuarioId != null && !usuarioId.isBlank()) {
            String uid = usuarioId.trim();
            return visibilidadRepository.findByUsuarioId(uid)
                    .map(entity -> buildVisibilidadResponse(entity))
                    .orElse(VisibilidadPermisosResponseDto.builder()
                            .usuarioId(uid)
                            .visibilidadCrearPlanAbastecimiento(false)
                            .visibilidadSupplyPlanTable(false)
                            .visibilidadCrearRubros(false)
                            .visibilidadBudgetCategoriasList(false)
                            .visibilidadCrearRequisicionFormView(false)
                            .visibilidadRequisicionesListView(false)
                            .build());
        }
        return VisibilidadPermisosResponseDto.builder()
                .visibilidadCrearPlanAbastecimiento(false)
                .visibilidadSupplyPlanTable(false)
                .visibilidadCrearRubros(false)
                .visibilidadBudgetCategoriasList(false)
                .visibilidadCrearRequisicionFormView(false)
                .visibilidadRequisicionesListView(false)
                .build();
    }

    private VisibilidadPermisosResponseDto buildVisibilidadResponse(ColaboradorVisibilidadData entity) {
        return VisibilidadPermisosResponseDto.builder()
                .colaboradorId(entity.getColaboradorId())
                .usuarioId(entity.getUsuarioId())
                .visibilidadCrearPlanAbastecimiento(entity.isVisibilidadCrearPlanAbastecimiento())
                .visibilidadSupplyPlanTable(entity.isVisibilidadSupplyPlanTable())
                .visibilidadCrearRubros(entity.isVisibilidadCrearRubros())
                .visibilidadBudgetCategoriasList(entity.isVisibilidadBudgetCategoriasList())
                .visibilidadCrearRequisicionFormView(entity.isVisibilidadCrearRequisicionFormView())
                .visibilidadRequisicionesListView(entity.isVisibilidadRequisicionesListView())
                .build();
    }

    public List<AsignacionResponseDto> listarTodas() {
        List<ColaboradorAsignacionData> all = repository.findAll();
        var group = all.stream().collect(Collectors.groupingBy(ColaboradorAsignacionData::getColaboradorId));

        return group.entrySet().stream().map(entry -> {
            String cid = entry.getKey();
            List<ColaboradorAsignacionData> items = entry.getValue();
            String nombre = colaboradorRepository.findById(cid)
                    .map(Colaborador::getNombreCompleto).orElse(null);

            List<AreaAsignadaDto> areas = items.stream().map(e -> {
                String n = departmentRepository.findById(e.getDepartamentoId())
                        .map(Department::getName).orElse(null);
                return AreaAsignadaDto.builder().departamentoId(e.getDepartamentoId()).departamentoNombre(n).build();
            }).collect(Collectors.toList());

            LocalDateTime now = items.get(0).getCreatedAt();
            return AsignacionResponseDto.builder()
                    .colaboradorId(cid).colaboradorNombre(nombre).areas(areas)
                    .createdAt(now).updatedAt(now).build();
        }).collect(Collectors.toList());
    }

    public List<ColaboradorAsignadoDto> obtenerColaboradoresPorDepartamento(Long departamentoId) {
        List<ColaboradorAsignacionData> entities = repository.findByDepartamentoId(departamentoId);

        return entities.stream()
                .map(e -> {
                    String nombre = colaboradorRepository.findById(e.getColaboradorId())
                            .map(Colaborador::getNombreCompleto)
                            .orElse(null);
                    return ColaboradorAsignadoDto.builder()
                            .colaboradorId(e.getColaboradorId())
                            .nombreCompleto(nombre)
                            .build();
                })
                .filter(dto -> dto.getNombreCompleto() != null)
                .collect(Collectors.toList());
    }

    public List<AsignacionResponseDto> obtenerPorFiltros(String colaboradorId, String usuarioId) {
        if (colaboradorId != null && !colaboradorId.isBlank()) {
            String id = colaboradorId.trim();
            Colaborador colaborador = colaboradorRepository.findById(id)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Colaborador no encontrado"));

            List<ColaboradorAsignacionData> entities = repository.findByColaboradorId(id);

            List<AreaAsignadaDto> areas = entities.stream()
                    .map(e -> {
                        String nombre = departmentRepository.findById(e.getDepartamentoId())
                                .map(Department::getName)
                                .orElse(null);
                        return AreaAsignadaDto.builder()
                                .departamentoId(e.getDepartamentoId())
                                .departamentoNombre(nombre)
                                .build();
                    })
                    .collect(Collectors.toList());

            LocalDateTime now = entities.isEmpty() ? LocalDateTime.now() : entities.get(0).getCreatedAt();

            return List.of(AsignacionResponseDto.builder()
                    .colaboradorId(id)
                    .colaboradorNombre(colaborador.getNombreCompleto())
                    .areas(areas)
                    .createdAt(now)
                    .updatedAt(now)
                    .build());
        }

        if (usuarioId != null && !usuarioId.isBlank()) {
            String uid = usuarioId.trim();
            ColaboradorVisibilidadData vis = visibilidadRepository.findByUsuarioId(uid)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Visibilidad no encontrada para el usuario"));
            if (vis.getColaboradorId() != null) {
                return obtenerPorFiltros(vis.getColaboradorId(), null);
            }
            return List.of();
        }

        return listarTodas();
    }
}
