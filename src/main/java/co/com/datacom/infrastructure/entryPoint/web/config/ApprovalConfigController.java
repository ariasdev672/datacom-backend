package co.com.datacom.infrastructure.entryPoint.web.config;

import co.com.datacom.domain.models.supplyorder.ApprovalLevel;
import co.com.datacom.domain.usecase.supplyorder.GetApprovalLevelsUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetUserApproversUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ApprovalConfigResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ApprovalLevelConfigDTO;
import co.com.datacom.infrastructure.entryPoint.web.config.mapper.ApprovalConfigMapper;
import co.com.datacom.util.WrapperResponse;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/supply-order/approval-config")
@RequiredArgsConstructor
public class ApprovalConfigController {
        private static final Logger log = LoggerFactory.getLogger(ApprovalConfigController.class);

        private final GetApprovalLevelsUseCase getApprovalLevelsUseCase;
        private final GetUserApproversUseCase getUserApproversUseCase;

        /**
         * GET /api/supply-order/approval-config/levels
         * Obtiene todos los niveles de aprobación disponibles con sus rangos y roles
         */
        @GetMapping("/levels")
        public ResponseEntity<WrapperResponse<List<ApprovalLevelConfigDTO>>> getApprovalLevels() {
                log.info("GET /api/supply-order/approval-config/levels - Obteniendo niveles de aprobación");

                try {
                        List<ApprovalLevel> levels = getApprovalLevelsUseCase.execute();
                        List<ApprovalLevelConfigDTO> levelDTOs = levels.stream()
                                        .map(ApprovalConfigMapper::toApprovalLevelConfigDTO)
                                        .toList();

                        return ResponseEntity.ok(new WrapperResponse<>(
                                        "Niveles de aprobación obtenidos exitosamente",
                                        levelDTOs));

                } catch (Exception e) {
                        log.error("Error obteniendo niveles de aprobación", e);
                        return ResponseEntity.internalServerError()
                                        .body(new WrapperResponse<>("Error interno del servidor", null));
                }
        }

        /**
         * GET /api/supply-order/approval-config/user/{userId}/level/{levelCode}
         * Obtiene la configuración completa de aprobadores para un usuario y nivel
         * específico
         */
        @GetMapping("/user/{userId}/level/{levelCode}")
        public ResponseEntity<WrapperResponse<ApprovalConfigResponseDTO>> getUserApprovalConfig(
                        @PathVariable String userId,
                        @PathVariable String levelCode) {

                log.info("GET /api/supply-order/approval-config/user/{}/level/{} - Obteniendo configuración de aprobadores",
                                userId, levelCode);

                try {
                        // Validar que el nivel existe
                        ApprovalLevel approvalLevel;
                        try {
                                approvalLevel = ApprovalLevel.valueOf(levelCode);
                        } catch (IllegalArgumentException e) {
                                log.warn("Nivel de aprobación inválido: {}", levelCode);
                                return ResponseEntity.badRequest()
                                                .body(new WrapperResponse<>(
                                                                "Nivel de aprobación inválido: " + levelCode, null));
                        }

                        // Obtener configuración de aprobadores
                        GetUserApproversUseCase.ApprovalConfigResult result = getUserApproversUseCase.execute(userId,
                                        approvalLevel);

                        ApprovalConfigResponseDTO responseDTO = ApprovalConfigMapper
                                        .toApprovalConfigResponseDTO(result);

                        return ResponseEntity.ok(new WrapperResponse<>(
                                        "Configuración de aprobadores obtenida exitosamente",
                                        responseDTO));

                } catch (Exception e) {
                        log.error("Error obteniendo configuración de aprobadores para usuario: {} y nivel: {}",
                                        userId, levelCode, e);
                        return ResponseEntity.internalServerError()
                                        .body(new WrapperResponse<>("Error interno del servidor", null));
                }
        }
}