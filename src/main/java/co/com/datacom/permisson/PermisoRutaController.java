package co.com.datacom.permisson;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


/**
 * PASO 6c — El controlador REST (adaptador de ENTRADA).
 * -----------------------------------------------------------------
 * Es la puerta por donde entra el mundo exterior (tu frontend Vue).
 * Fíjate que este controlador depende de las INTERFACES de los casos
 * de uso (RegistrarPermisoRutaUseCase, ConsultarPermisosUsuarioUseCase),
 * no de las clases concretas — Spring se encarga de inyectar la
 * implementación real automáticamente.
 *
 * Endpoints:
 *   POST /api/permisos-ruta            -> registra/actualiza un permiso
 *   GET  /api/permisos-ruta/{idUsuario} -> lista los permisos de ese usuario
 */

@RestController
@RequestMapping("/api/permisos-ruta")
public class PermisoRutaController {
    private final RegistrarPermisoRutaUseCase registrarPermisoRutaUseCase;
    private final ConsultarPermisosUsuarioUseCase consultarPermisosUsuarioUseCase;


    public PermisoRutaController(RegistrarPermisoRutaUseCase registrarPermisoRutaUseCase,
            ConsultarPermisosUsuarioUseCase consultarPermisosUsuarioUseCase) {
        this.registrarPermisoRutaUseCase = registrarPermisoRutaUseCase;
        this.consultarPermisosUsuarioUseCase = consultarPermisosUsuarioUseCase;
    }


    @PostMapping
    public ResponseEntity<PermisoRutaResponse> registrarPermisoRuta(@RequestBody RegistrarPermisoRutaRequest request) {
        PermisoRuta permisoRuta = new PermisoRuta(request.getIdUsuario(), request.getRuta(), request.isEnabled());
        registrarPermisoRutaUseCase.register(permisoRuta);
        return ResponseEntity.ok(new PermisoRutaResponse(permisoRuta.getRuta(), permisoRuta.isEnabled()));
    }


    @GetMapping("/{idUsuario}")
    public ResponseEntity<List<PermisoRutaResponse>> getMethodName(@RequestParam String param) {
        List<PermisoRutaResponse> permisos = consultarPermisosUsuarioUseCase
        .consultarPorUsuario(UUID.fromString(param))
        .stream()
        .map(permiso -> new PermisoRutaResponse(permiso.getRuta(), permiso.isEnabled()))
        .collect(Collectors.toList());
        return ResponseEntity.ok().body(permisos);
    }
    
}
