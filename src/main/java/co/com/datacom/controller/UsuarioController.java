package co.com.datacom.controller;

import java.util.List;
import java.util.Optional;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.dto.UsuarioDto;
import co.com.datacom.entity.User;
import co.com.datacom.repository.ITerceroRepository;
import co.com.datacom.repository.UsuarioRepository;
import co.com.datacom.entity.Tercero;
import co.com.datacom.service.UsuarioService;

import co.com.datacom.infrastructure.drivenAdapter.jpa.access.JPAUserAccessRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.access.data.UserAccessData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.talentohumano.JPAColaboradorRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.talentohumano.data.ColaboradorData;

@Slf4j
@RestController
@RequestMapping(value = "/usuario")
public class UsuarioController {
    Logger logger = LoggerFactory.getLogger(UsuarioController.class);

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ITerceroRepository terceroRepository;

    @Autowired
    private JPAUserAccessRepository userAccessRepository;

    @Autowired
    private JPAColaboradorRepository colaboradorRepository;

    @GetMapping("/")
    public ResponseEntity<List<UsuarioDto>> listar(){
        logger.info("GET /usuario/ - listando usuarios");
        return ResponseEntity.ok().body(this.usuarioService.listaUsuarios());
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UsuarioDto> listarPorId(@PathVariable("id") Long id){
        logger.info("GET /usuario/{} - buscando por id", id);
        UsuarioDto oUsuario = this.usuarioService.listarPorId(id);
        if(oUsuario.getId() > 0) {
            return ResponseEntity.ok().body(oUsuario);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/authenticate")
    public String generateToken(@RequestBody User usuario) throws Exception{
        try {
        }catch (Exception ex){
            throw new Exception(""+ ex.toString());
        }
        return usuario.getUsername();
    }

    @PostMapping(value="/")
    public ResponseEntity<?> registrar(@RequestBody User usuario){
        Long idUsuario = usuarioService.registrar(usuario);
        return  ResponseEntity.status(HttpStatus.CREATED).body(idUsuario);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody User usuario, @PathVariable("id") Long id) throws Exception {
        Optional<User> oUsuario = this.usuarioService.listarUsuarioPorId(id);
        if(!oUsuario.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        User usuarioDB = oUsuario.get();
        usuario.setFechaCreacion(usuarioDB.getFechaCreacion());
        usuario.setUsuarioCreacion(usuarioDB.getUsuarioCreacion());
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.registrar(usuario));
    }

    @PutMapping(value = "/profile", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateProfile(@RequestBody java.util.Map<String, String> body,
                                            org.springframework.security.core.Authentication auth) {
        logger.info("=== updateProfile called ===");
        logger.info("Authenticated user: {}", auth != null ? auth.getName() : "NULL");
        logger.info("Request body fields: {}", body.keySet());
        logger.info("Full body: {}", body);

        try {
            if (auth == null) {
                logger.error("Authentication is NULL — request reached controller without auth");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(java.util.Map.of("error", "No autenticado"));
            }

            String username = auth.getName();
            logger.info("Step 1 — looking up user in 'users' table by username: {}", username);

            Optional<User> userOpt = usuarioRepository.findByUsername(username);
            if (userOpt.isPresent()) {
                logger.info("User found in 'users' table, proceeding with legacy update");
                return updateLegacyUser(userOpt.get(), body);
            }
            logger.warn("User NOT found in 'users' table, trying 'user_access' table...");

            Optional<UserAccessData> accessOpt = userAccessRepository.findByUsername(username);
            if (accessOpt.isPresent()) {
                logger.info("User found in 'user_access' table, proceeding with collaborator update");
                return updateCollaboratorUser(accessOpt.get(), body);
            }

            logger.error("User not found in ANY authentication source: {}", username);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(java.util.Map.of("error", "Usuario no encontrado"));

        } catch (Exception e) {
            logger.error("Unexpected error in updateProfile: ", e);
            java.util.Map<String, String> err = new java.util.HashMap<>();
            err.put("error", "Error interno al actualizar perfil");
            err.put("detail", e.getMessage() != null ? e.getMessage() : "Unknown error");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(err);
        }
    }

    private ResponseEntity<?> updateLegacyUser(User user, java.util.Map<String, String> body) {
        logger.info("=== updateLegacyUser ===");
        logger.info("User id={}, username={}, tenant={}", user.getId(), user.getUsername(), user.getTenant());

        try {
            if (body.containsKey("email")) {
                String newEmail = body.get("email");
                logger.info("Updating email to: {}", newEmail);
                Tercero t = user.getTercero();
                if (t != null) {
                    t.setEmail(newEmail);
                    terceroRepository.save(t);
                    logger.info("Email updated in Tercero id={}", t.getId());
                } else {
                    logger.warn("User id={} has no Tercero associated — cannot update email", user.getId());
                }
            }

            if (body.containsKey("username")) {
                String newUsername = body.get("username");
                logger.info("Updating username to: {}", newUsername);
                user.setUsername(newUsername);
            }

            if (body.containsKey("tenant")) {
                String newTenant = body.get("tenant");
                logger.info("Updating tenant to: {}", newTenant);
                user.setTenant(newTenant);
            }

            User saved = usuarioRepository.save(user);
            logger.info("User saved successfully: id={}", saved.getId());

            java.util.Map<String, Object> result = new java.util.HashMap<>();
            result.put("id", saved.getId());
            result.put("username", saved.getUsername());
            result.put("tenant", saved.getTenant());
            result.put("email", saved.getEmail());
            result.put("nombreCompleto", saved.getNombreTercero());

            logger.info("Response: {}", result);
            return ResponseEntity.ok(result);

        } catch (Exception e) {
            logger.error("Error updating legacy user id={}: ", user.getId(), e);
            throw e;
        }
    }

    private ResponseEntity<?> updateCollaboratorUser(UserAccessData access, java.util.Map<String, String> body) {
        logger.info("=== updateCollaboratorUser ===");
        logger.info("Access id={}, collaboratorId={}, username={}", access.getId(), access.getCollaboratorId(), access.getUsername());

        try {
            if (body.containsKey("username")) {
                String newUsername = body.get("username");
                logger.info("Updating username in user_access to: {}", newUsername);
                access.setUsername(newUsername);
                userAccessRepository.save(access);
                logger.info("Username updated in user_access id={}", access.getId());
            }

            if (body.containsKey("email")) {
                String newEmail = body.get("email");
                logger.info("Updating email in colaboradores to: {}", newEmail);
                String collaboratorId = access.getCollaboratorId();
                if (collaboratorId != null && !collaboratorId.isBlank()) {
                    Optional<ColaboradorData> colOpt = colaboradorRepository.findById(collaboratorId);
                    if (colOpt.isPresent()) {
                        ColaboradorData col = colOpt.get();
                        col.setCorreoElectronico(newEmail);
                        colaboradorRepository.save(col);
                        logger.info("Email updated in colaboradores id={}", collaboratorId);
                    } else {
                        logger.warn("Collaborator not found by id={} — cannot update email", collaboratorId);
                    }
                } else {
                    logger.warn("user_access has no collaboratorId — cannot update email");
                }
            }

            Optional<ColaboradorData> colOpt = colaboradorRepository.findById(access.getCollaboratorId());
            String nombreCompleto = null;
            String email = null;
            if (colOpt.isPresent()) {
                ColaboradorData col = colOpt.get();
                nombreCompleto = col.getNombreCompleto();
                email = body.containsKey("email") ? body.get("email") : col.getCorreoElectronico();
            }

            java.util.Map<String, Object> result = new java.util.HashMap<>();
            result.put("id", access.getId());
            result.put("username", access.getUsername());
            result.put("tenant", "");
            result.put("email", email != null ? email : "");
            result.put("nombreCompleto", nombreCompleto != null ? nombreCompleto : "");
            result.put("source", "user_access");

            logger.info("Response: {}", result);
            return ResponseEntity.ok(result);

        } catch (Exception e) {
            logger.error("Error updating collaborator user access id={}: ", access.getId(), e);
            throw e;
        }
    }
}
