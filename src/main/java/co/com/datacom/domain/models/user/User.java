package co.com.datacom.domain.models.user;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder(toBuilder = true)
public class User {
    private final Long id;
    private final String username;
    private final String tenant;
    private final String email;
    private final String nombreCompleto;
    private final List<String> roles;
    private final Boolean estado;
}
