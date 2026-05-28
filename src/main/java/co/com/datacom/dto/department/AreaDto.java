package co.com.datacom.dto.department;

import co.com.datacom.domain.models.common.EstadoRegistro;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AreaDto {
    private Long id;

    @NotBlank(message = "El nombre del área es requerido")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    private String name;

    private String manager;
    private String description;

    @NotNull(message = "El estado del área es requerido")
    private EstadoRegistro status;

    private Long departmentId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
