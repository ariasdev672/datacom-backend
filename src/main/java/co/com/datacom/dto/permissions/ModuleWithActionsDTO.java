package co.com.datacom.dto.permissions;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ModuleWithActionsDTO {
    private Long id;
    private String code;
    private String name;
    private String description;
    private String icon;
    private Integer displayOrder;
    private List<ActionDTO> actions;
}
