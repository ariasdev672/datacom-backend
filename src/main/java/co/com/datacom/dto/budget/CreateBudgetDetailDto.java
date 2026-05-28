package co.com.datacom.dto.budget;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateBudgetDetailDto {

    @NotBlank(message = "El nombre del área es requerido")
    @Size(max = 200, message = "El nombre del área no puede superar los 200 caracteres")
    @JsonProperty("area_name")
    @JsonAlias("areaName")
    private String areaName;

    @NotBlank(message = "La descripción es requerida")
    @Size(max = 2000, message = "La descripción no puede superar los 2000 caracteres")
    private String description;

    @NotNull(message = "La cantidad es requerida")
    @Min(value = 1, message = "La cantidad debe ser al menos 1")
    private Integer quantity;

    @NotNull(message = "El valor gastado es requerido")
    @DecimalMin(value = "0.01", message = "El valor gastado debe ser mayor a cero")
    @JsonProperty("spent_amount")
    @JsonAlias("spentAmount")
    private BigDecimal spentAmount;

    @NotNull(message = "El total del pedido es requerido")
    @DecimalMin(value = "0.01", message = "El total del pedido debe ser mayor a cero")
    @JsonProperty("order_total")
    @JsonAlias("orderTotal")
    private BigDecimal orderTotal;
}
