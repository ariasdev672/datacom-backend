package co.com.datacom.infrastructure.entryPoint.web.config.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class ApprovalLevelConfigDTO {
    private String code;           // "CUANTIA_SIMPLE_LOGISTICA"
    private String description;    // "Cuantía Simple Logística"
    private BigDecimal minAmount;  // 0
    private BigDecimal maxAmount;  // 5694000
    private String voBoRole;       // "LIDER" - ROL REQUERIDO PARA VOBO
    private String decisionRole;   // "LIDER" - ROL REQUERIDO PARA DECISIÓN
} 