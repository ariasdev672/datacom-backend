package co.com.datacom.controller;

import co.com.datacom.dto.UsuarioDto;
import co.com.datacom.repository.UsuarioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/usuarios")
public class UsuariosController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<UsuarioDto>> listarUsuarios() {
        log.info("GET /usuarios/ - Listando todos los usuarios con tercero y rol");

        try {
            List<UsuarioDto> usuarios = usuarioRepository.findAll().stream()
                .map(user -> UsuarioDto.builder()
                        .id(user.getId())
                        .username(user.getUsername())
                        .nombre(user.getNombreTercero())
                        .email(user.getEmail())
                        .tercero(user.getTercero())
                        .rol(user.getRoles() != null && !user.getRoles().isEmpty() ? user.getRoles().get(0) : null)
                        .build())
                .collect(Collectors.toList());
        log.info("GET /usuarios/ - Total usuarios encontrados: {}", usuarios.size());
        return ResponseEntity.ok(usuarios);
    } catch (DataAccessException e) {
        log.error("GET /usuarios/ - Error de acceso a datos: {}", e.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        catch(Exception e){
            log.error("GET /usuarios/ - Error inesperado al listar usuarios: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
