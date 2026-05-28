package co.com.datacom.dto.budget;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateBudgetDto {

    @NotBlank(message = "El ID (UUID) es requerido")
    private String id;

    @NotBlank(message = "El nombre del presupuesto es requerido")
    @Size(min = 3, max = 200, message = "El nombre debe tener entre 3 y 200 caracteres")
    private String name;

    @NotNull(message = "El año fiscal es requerido")
    @JsonProperty("fiscal_year")
    @JsonAlias("fiscalYear")
    private Integer fiscalYear;

    @NotBlank(message = "El área responsable es requerida")
    @JsonProperty("responsible_area")
    @JsonAlias("responsibleArea")
    private String responsibleArea;

    @NotBlank(message = "El centro de costo es requerido")
    @JsonProperty("cost_center_id")
    @JsonAlias("costCenterId")
    private String costCenterId;

    private String status;
}
