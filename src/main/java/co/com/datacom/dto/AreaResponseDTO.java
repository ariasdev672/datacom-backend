package co.com.datacom.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AreaResponseDTO {
    private Long id;
    private String name;
    private String manager;
    private String description;
    private String status;
    private LocalDateTime createdAt;
}
