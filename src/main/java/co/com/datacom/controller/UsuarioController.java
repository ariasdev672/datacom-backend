package co.com.datacom.controller;

import java.util.List;
import java.util.Optional;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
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
import co.com.datacom.service.UsuarioService;

@Slf4j
@RestController
@RequestMapping(value = "/usuario")
public class UsuarioController {
    Logger logger = LoggerFactory.getLogger(UsuarioController.class);

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/")
    public ResponseEntity<List<UsuarioDto>> listar(){
        logger.info("Ingresa al controller");
        return ResponseEntity.ok().body(this.usuarioService.listaUsuarios());
    }
    
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UsuarioDto> listarPorId(@PathVariable("id") Long id){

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
}
