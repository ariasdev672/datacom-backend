package co.com.datacom.controller;

import co.com.datacom.dto.UsuarioDto;
import co.com.datacom.entity.AuthRequest;
import co.com.datacom.entity.Usuario;
import co.com.datacom.repository.UsuarioRepository;
import co.com.datacom.service.UsuarioService;
import co.com.datacom.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/")
    public ResponseEntity<List<UsuarioDto>> listar(){

        return ResponseEntity.ok().body(this.usuarioService.listaUsuarios());
    }

    @PostMapping("/authenticate")
    public String generateToken(@RequestBody Usuario usuario) throws Exception{
      try {
      }catch (Exception ex){
          throw new Exception(""+ ex.toString());
      }

        return usuario.getUsername();
    }
    @PostMapping(value="/")
    public ResponseEntity<?> registrar(@RequestBody Usuario usuario){
        Long idUsuario = usuarioService.registrar(usuario);
      return  ResponseEntity.status(HttpStatus.CREATED).body(idUsuario);
    }
}
