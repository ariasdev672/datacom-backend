package co.com.datacom.dto.department;

import co.com.datacom.domain.models.common.EstadoRegistro;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class DepartmentResponseDto {
    private Long id;
    private String name;
    private String code;
    private String description;
    private EstadoRegistro status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<AreaDto> areas;
}
