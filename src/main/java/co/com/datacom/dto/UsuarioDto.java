package co.com.datacom.dto;

import co.com.datacom.entity.Role;
import co.com.datacom.entity.Tercero;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UsuarioDto {
	private Long id;
    private String username;
    private String nombre;
    private String email;
    private Tercero tercero;
    private Role rol;
}
