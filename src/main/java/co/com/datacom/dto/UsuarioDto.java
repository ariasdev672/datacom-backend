package co.com.datacom.dto;

import co.com.datacom.entity.Rol;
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
    private Tercero tercero;
    private Rol rol;
}
