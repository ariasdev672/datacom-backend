package co.com.datacom.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AreaRequestDTO {
    @NotBlank(message = "El nombre del área es obligatorio")
    @Size(min = 3, max = 150, message = "El nombre debe tener entre 3 y 150 caracteres")
    private String name;

    @Size(max = 150)
    private String manager;

    @Size(max = 255)
    private String description;

    @NotBlank(message = "El estado es obligatorio")
    private String status;
}
