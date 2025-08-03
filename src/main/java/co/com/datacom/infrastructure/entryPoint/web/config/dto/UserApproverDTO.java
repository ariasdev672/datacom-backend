package co.com.datacom.infrastructure.entryPoint.web.config.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class UserApproverDTO {
    private String userId;        // "lider123"
    private String name;          // "Juan Pérez - Líder"
    private String email;         // "juan.perez@empresa.com"
    private String role;          // "LIDER"
} 