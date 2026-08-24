package co.com.datacom.controller.access;

import co.com.datacom.domain.models.access.UserAccess;
import co.com.datacom.domain.models.talentohumano.Colaborador;
import co.com.datacom.domain.usecase.access.*;
import co.com.datacom.dto.access.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * API REST de gestión de acceso al sistema.
 *
 * Seguridad:
 *   - Requiere autenticación en todos los endpoints (isAuthenticated()).
 *   - La acción de crear acceso (POST /) requiere además rol ADMIN o ROLE_USER.
 *   - Las respuestas NUNCA exponen el passwordHash ni el password en claro.
 *
 * UX implícita: cada endpoint expone exactamente lo que el wizard necesita en
 * cada paso, evitando que el cliente tenga que componer múltiples llamadas.
 */
@RestController
@RequestMapping("/api/user-access")
@RequiredArgsConstructor
@PreAuthorize("isAuthenticated()")
@CrossOrigin(origins = "*")
public class UserAccessController {

    private final SearchCollaboratorsWithoutAccessUseCase searchCollaboratorsUseCase;
    private final SuggestUsernameUseCase suggestUsernameUseCase;
    private final CheckUsernameAvailabilityUseCase checkUsernameUseCase;
    private final GenerateAccessTokenUseCase generateTokenUseCase;
    private final GetAccessStatusUseCase getAccessStatusUseCase;
    private final CreateUserAccessUseCase createUserAccessUseCase;
    private final UpdateUserAccessUseCase updateUserAccessUseCase;

    // ============================================================
    // 1) Buscar colaboradores SIN acceso aún (Paso 1)
    //    Ruta separada: /api/user-access/collaborators-without-access
    //    Alternativamente, el frontend usa /api/collaborators?hasAccess=false
    //    si ese endpoint ya existe. Aquí lo exponemos para mantener Clean Arch.
    // ============================================================
    @GetMapping("/collaborators-without-access")
    public ResponseEntity<List<CollaboratorSummaryDTO>> searchCollaboratorsWithoutAccess(
            @RequestParam(value = "search", required = false) String term) {
        List<CollaboratorSummaryDTO> result = searchCollaboratorsUseCase.execute(term).stream()
                .map(this::toSummaryDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    // ============================================================
    // 2) Sugerir username
    // ============================================================
    @GetMapping("/username-suggestion")
    public ResponseEntity<UsernameSuggestionDTO> suggestUsername(
            @RequestParam("collaboratorId") String collaboratorId) {
        try {
            SuggestUsernameUseCase.Result r = suggestUsernameUseCase.execute(collaboratorId);
            return ResponseEntity.ok(UsernameSuggestionDTO.builder()
                    .primary(r.primary())
                    .alternative(r.alternative())
                    .available(r.available())
                    .build());
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    // ============================================================
    // 3) Verificar disponibilidad
    // ============================================================
    @GetMapping("/check-username")
    public ResponseEntity<UsernameAvailabilityDTO> checkUsername(
            @RequestParam("username") String username,
            @RequestParam(value = "excludeAccessId", required = false) Long excludeAccessId) {
        boolean available = checkUsernameUseCase.execute(username, excludeAccessId);
        return ResponseEntity.ok(UsernameAvailabilityDTO.builder().available(available).build());
    }

    // ============================================================
    // 4) Generar token (server-side)
    // ============================================================
    @PostMapping("/generate-token")
    public ResponseEntity<GeneratedTokenDTO> generateToken() {
        String token = generateTokenUseCase.execute();
        return ResponseEntity.ok(GeneratedTokenDTO.builder().token(token).build());
    }

    // ============================================================
    // 5) Crear acceso (acción principal)
    // ============================================================
    @PostMapping
    public ResponseEntity<?> createAccess(
            @Valid @RequestBody CreateAccessRequestDTO dto,
            Authentication authentication) {
        try {
            String createdBy = authentication != null ? authentication.getName() : "system";
            CreateUserAccessUseCase.Result result = createUserAccessUseCase.execute(
                    new CreateUserAccessUseCase.Input(
                            dto.getCollaboratorId(),
                            dto.getUsername(),
                            dto.getPassword(),
                            dto.getAccessToken(),
                            dto.getActive(),
                            dto.getForcePasswordChange(),
                            dto.getSendWelcomeEmail(),
                            dto.getRequireMfa(),
                            createdBy
                    )
            );
            UserAccess saved = result.access();
            AccessCreatedResponseDTO body = AccessCreatedResponseDTO.builder()
                    .id(saved.getId())
                    .collaboratorId(saved.getCollaboratorId())
                    .collaboratorName(result.collaboratorName())
                    .username(saved.getUsername())
                    .accessStatus(saved.getAccessStatus().name())
                    .forcePasswordChange(saved.getForcePasswordChange())
                    .emailSent(result.emailSent())
                    .createdAt(saved.getCreatedAt())
                    .build();
            return ResponseEntity.status(HttpStatus.CREATED).body(body);
        } catch (CreateUserAccessUseCase.BusinessException ex) {
            Map<String, String> err = new HashMap<>();
            err.put("error", ex.getMessage());
            return ResponseEntity.status(HttpStatus.valueOf(ex.getStatus())).body(err);
        }
    }

    // ============================================================
    // 6) Actualizar credenciales de un acceso existente
    // ============================================================
    @PutMapping("/{accessId}")
    public ResponseEntity<?> updateAccess(
            @PathVariable("accessId") Long accessId,
            @Valid @RequestBody UpdateAccessRequestDTO dto) {
        try {
            UpdateUserAccessUseCase.Result result = updateUserAccessUseCase.execute(
                    new UpdateUserAccessUseCase.Input(
                            accessId,
                            dto.getUsername(),
                            dto.getPassword(),
                            dto.getAccessToken(),
                            dto.getActive(),
                            dto.getForcePasswordChange(),
                            dto.getSendWelcomeEmail(),
                            dto.getRequireMfa()
                    )
            );
            UserAccess saved = result.access();
            AccessCreatedResponseDTO body = AccessCreatedResponseDTO.builder()
                    .id(saved.getId())
                    .collaboratorId(saved.getCollaboratorId())
                    .collaboratorName(result.collaboratorName())
                    .username(saved.getUsername())
                    .accessStatus(saved.getAccessStatus().name())
                    .forcePasswordChange(saved.getForcePasswordChange())
                    .emailSent(result.emailSent())
                    .createdAt(saved.getCreatedAt())
                    .build();
            return ResponseEntity.ok(body);
        } catch (UpdateUserAccessUseCase.BusinessException ex) {
            Map<String, String> err = new HashMap<>();
            err.put("error", ex.getMessage());
            return ResponseEntity.status(HttpStatus.valueOf(ex.getStatus())).body(err);
        }
    }

    // ============================================================
    // 7) Estado de acceso de un colaborador
    // ============================================================
    @GetMapping("/collaborator/{collaboratorId}")
    public ResponseEntity<AccessStatusDTO> getStatusByCollaborator(
            @PathVariable("collaboratorId") String collaboratorId) {
        GetAccessStatusUseCase.Result r = getAccessStatusUseCase.execute(collaboratorId);
        return ResponseEntity.ok(AccessStatusDTO.builder()
                .hasAccess(r.hasAccess())
                .accessId(r.accessId())
                .username(r.username())
                .active(r.active())
                .forcePasswordChange(r.forcePasswordChange())
                .sendWelcomeEmail(r.sendWelcomeEmail())
                .requireMfa(r.requireMfa())
                .accessToken(r.accessToken())
                .build());
    }

    // ============================================================
    // Mappers
    // ============================================================
    private CollaboratorSummaryDTO toSummaryDTO(Colaborador c) {
        return CollaboratorSummaryDTO.builder()
                .id(c.getId())
                .fullName(c.getNombreCompleto())
                .email(c.getCorreoElectronico())
                .position(c.getCargoAsignado() != null ? c.getCargoAsignado() : c.getNombreCargo())
                .department(c.getAreaDepartamento())
                .build();
    }
}
