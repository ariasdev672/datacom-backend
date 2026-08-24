package co.com.datacom.dto;

import java.util.List;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ColaboradorRutaRequestDto {
    @NotBlank(message = "El colaboradorId es obligatorio")
    private String colaboradorId;

    @NotNull(message = "Las rutas son obligatorias")
    private List<String> rutaPaths;

    private List<String> rutaNombres;
}
