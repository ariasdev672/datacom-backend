package co.com.datacom.domain.models.supplyorder;

import java.math.BigDecimal;

public enum ApprovalLevel {
    CUANTIA_SIMPLE_LOGISTICA(
        "Cuantía Simple Logística", 
        new BigDecimal("0"), 
        new BigDecimal("5694000"),
        "LIDER",
        "LIDER"
    ),
    CUANTIA_SIMPLE_GENERAL(
        "Cuantía Simple General", 
        new BigDecimal("0"), 
        new BigDecimal("5694000"),
        "LIDER",
        "SUBDIRECTOR_A_CARGO"
    ),
    MINIMA_CUANTIA(
        "Mínima Cuantía", 
        new BigDecimal("5694000"), 
        new BigDecimal("21352500"),
        "SUBDIRECTOR_A_CARGO",
        "SUBDIRECTOR_ADMINISTRATIVO"
    );
    
    private final String description;
    private final BigDecimal minAmount;
    private final BigDecimal maxAmount;
    private final String voBoRole;      // Rol requerido para dar VoBo
    private final String decisionRole;  // Rol requerido para tomar decisión
    
    ApprovalLevel(String description, BigDecimal minAmount, BigDecimal maxAmount, 
                  String voBoRole, String decisionRole) {
        this.description = description;
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
        this.voBoRole = voBoRole;
        this.decisionRole = decisionRole;
    }
    
    public String getDescription() { 
        return description; 
    }
    
    public BigDecimal getMinAmount() { 
        return minAmount; 
    }
    
    public BigDecimal getMaxAmount() { 
        return maxAmount; 
    }
    
    public String getVoBoRole() { 
        return voBoRole; 
    }
    
    public String getDecisionRole() { 
        return decisionRole; 
    }
    
    /**
     * Verifica si el monto está dentro del rango permitido para este nivel
     */
    public boolean isAmountInRange(BigDecimal amount) {
        if (amount == null) return false;
        return amount.compareTo(minAmount) >= 0 && amount.compareTo(maxAmount) <= 0;
    }
    
    /**
     * Encuentra el nivel de aprobación apropiado para un monto dado
     */
    public static ApprovalLevel findByAmount(BigDecimal amount) {
        for (ApprovalLevel level : values()) {
            if (level.isAmountInRange(amount)) {
                return level;
            }
        }
        return null;
    }
} 