package co.com.datacom.dto.costcenter;

import co.com.datacom.domain.models.costcenter.CostCenterState;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateCostCenterDto {

    @NotBlank(message = "El ID (UUID) es requerido")
    private String id;

    @NotBlank(message = "El código es requerido")
    @Size(max = 50, message = "El código no puede superar los 50 caracteres")
    private String code;

    @NotBlank(message = "El nombre del centro de costo es requerido")
    @Size(min = 3, max = 150, message = "El nombre debe tener entre 3 y 150 caracteres")
    private String name;

    @NotNull(message = "El presupuesto asignado es requerido")
    @DecimalMin(value = "0.01", message = "El presupuesto debe ser un valor positivo mayor a cero")
    private BigDecimal budget;

    @NotNull(message = "El estado es requerido")
    private CostCenterState state;
}
