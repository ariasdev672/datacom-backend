package co.com.datacom.domain.usecase.aprobador;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import co.com.datacom.dto.aprobador.AprobadorResponseDto;
import co.com.datacom.dto.aprobador.CreateAprobadorDto;
import co.com.datacom.infrastructure.drivenAdapter.jpa.aprobador.SistemaAprobadorJpaRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.aprobador.data.SistemaAprobadorData;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AprobadorSistemaUseCase {

    private final SistemaAprobadorJpaRepository repository;

    @Transactional
    public AprobadorResponseDto createOrUpdate(CreateAprobadorDto dto) {
        if (!dto.isPuedeCrear() && !dto.isPuedeActualizar() && !dto.isPuedeEliminar()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Debe marcar al menos una categoría de aprobación (crear, actualizar o eliminar).");
        }
        String collabId = dto.getCollaboratorId().trim();
        SistemaAprobadorData entity = repository.findByCollaboratorId(collabId)
                .orElse(SistemaAprobadorData.builder().collaboratorId(collabId).build());
        entity.setPuedeCrear(dto.isPuedeCrear());
        entity.setPuedeActualizar(dto.isPuedeActualizar());
        entity.setPuedeEliminar(dto.isPuedeEliminar());
        entity.setUpdatedAt(LocalDateTime.now());
        entity = repository.save(entity);
        return toDto(entity);
    }

    public List<AprobadorResponseDto> findAll() {
        return repository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private AprobadorResponseDto toDto(SistemaAprobadorData e) {
        return AprobadorResponseDto.builder()
                .id(e.getId())
                .collaboratorId(e.getCollaboratorId())
                .puedeCrear(e.isPuedeCrear())
                .puedeActualizar(e.isPuedeActualizar())
                .puedeEliminar(e.isPuedeEliminar())
                .createdAt(e.getCreatedAt())
                .updatedAt(e.getUpdatedAt())
                .build();
    }
}
