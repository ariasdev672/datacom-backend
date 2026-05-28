package co.com.datacom.dto.permissions;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SavePermissionsRequestDTO {

    @NotNull(message = "La lista de acciones es obligatoria (puede ser vacía para revocar todo)")
    private List<Long> actionIds;
}
