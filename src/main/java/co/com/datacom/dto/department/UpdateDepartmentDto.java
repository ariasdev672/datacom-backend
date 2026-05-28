package co.com.datacom.dto.department;

import co.com.datacom.domain.models.common.EstadoRegistro;
import jakarta.validation.Valid;
import lombok.Data;

import java.util.List;

@Data
public class UpdateDepartmentDto {
    private String name;
    private String code;
    private String description;
    private EstadoRegistro status;

    @Valid
    private List<AreaDto> areas;
}
