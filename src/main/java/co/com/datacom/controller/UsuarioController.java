package co.com.datacom.controller;

import co.com.datacom.entity.AuthRequest;
import co.com.datacom.entity.Usuario;
import co.com.datacom.repository.UsuarioRepository;
import co.com.datacom.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping(value = "/")
public class UsuarioController {

   /* @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;
*/
    @Autowired
    UsuarioRepository usuarioRepository;

    @GetMapping("/")
    public  String f(){
        return "Hola mundo";
    }

    @PostMapping("/authenticate")
    public String generateToken(@RequestBody AuthRequest authRequest) throws Exception{
      System.out.println("Hola Mundo");
      System.out.println("Usuario que llega: " + authRequest.getUserName());
      try {
       //   authenticationManager.authenticate(
         //         new UsernamePasswordAuthenticationToken(authRequest.getUserName(),authRequest.getPassword())
         // );
      }catch (Exception ex){
          throw new Exception(""+ ex.toString());
      }
     Usuario usuario =  usuarioRepository.findByUserName(authRequest.getUserName()).orElse(null);
     // return jwtUtil.generateToken(authRequest.getUserName());
        return usuario.getUserName();
    }
}
