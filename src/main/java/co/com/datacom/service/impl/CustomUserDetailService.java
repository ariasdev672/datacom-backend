package co.com.datacom.service.impl;

import co.com.datacom.entity.Usuario;
import co.com.datacom.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
/*import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
*/
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class CustomUserDetailService  {

    @Autowired
    private UsuarioRepository usuarioRepository;

   /* @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
      Optional<Usuario> usuario = usuarioRepository.findByUserName(username);
      System.out.println("llego hasta aqui");
        return usuario.map(GroupUserDetails::new).orElseThrow(()-> new UsernameNotFoundException("Usuario no encontrado"));
    }*/

}
