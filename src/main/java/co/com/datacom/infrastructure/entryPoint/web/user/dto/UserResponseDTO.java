package co.com.datacom.infrastructure.entryPoint.web.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDTO {
    private Long id;
    private String username;
    private String tenant;
    private String email;
    private String nombreCompleto;
    private List<String> roles;
    private Boolean estado;
} 