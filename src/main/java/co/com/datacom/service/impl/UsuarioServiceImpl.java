package co.com.datacom.service.impl;

import co.com.datacom.dto.UsuarioDto;
import co.com.datacom.entity.Usuario;
import co.com.datacom.repository.UsuarioRepository;
import co.com.datacom.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {


   @Autowired
   private UsuarioRepository usuarioRepository;
    @Autowired
    private BCryptPasswordEncoder bcrypt;

    @Override
    public Usuario autenticar() {
        return null;
    }

    @Override
    public Long registrar(Usuario usuario) {
       usuario.setPassword(bcrypt.encode(usuario.getPassword()));
        return usuarioRepository.save(usuario).getId();
    }

    @Override
    public List<UsuarioDto> listaUsuarios() {
       List<UsuarioDto> listaUsuarios = new ArrayList<>();
        usuarioRepository.findAll().forEach( user->
                listaUsuarios.add(new UsuarioDto(user.getUsername(),user.getTercero(), user.getRol()))
        );

        return listaUsuarios;
    }

}
