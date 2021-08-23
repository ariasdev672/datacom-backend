package co.com.datacom.organizaciones.entity;

import co.com.datacom.entity.Comunidad;
import co.com.datacom.parametrizacion.entity.Persona;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public abstract class OrganizacionBase {
	
	private final String nombre;
	private final Comunidad locacion;
	private final String tipoActividad;
	private final String email;
	private final Persona contacto;
	private final String telefono;
	private final String direccion;
	
}
