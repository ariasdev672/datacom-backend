package co.com.datacom.service.impl;

import co.com.datacom.dto.UsuarioDto;
import co.com.datacom.entity.Tercero;
import co.com.datacom.entity.User;
import co.com.datacom.repository.ITerceroRepository;
import co.com.datacom.repository.UsuarioRepository;
import co.com.datacom.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;

@Service
public class UsuarioServiceImpl implements UsuarioService {


   @Autowired
   private UsuarioRepository usuarioRepository;
   
   @Autowired
   private ITerceroRepository terceroRepository;
   
    //@Autowired
    //private BCryptPasswordEncoder bcrypt;

    @Override
    public User autenticar() {
        return null;
    }

    @Transactional
    @Override
    public Long registrar(User usuario) {
       //usuario.setPassword(bcrypt.encode(usuario.getPassword()));
       Tercero t = usuario.getTercero();
       usuario.getTercero().setId(terceroRepository.save(t).getId());
    	   
        return usuarioRepository.save(usuario).getId();
    }

    @Override
    public List<UsuarioDto> listaUsuarios() {
       List<UsuarioDto> listaUsuarios = new ArrayList<>();
        usuarioRepository.findAll().forEach( user->
                listaUsuarios.add(UsuarioDto.builder()
                                .id(user.getId())
                                .username(user.getUsername())
                                .nombre(user.getNombreTercero())
                                .email(user.getEmail())
                        .build())
        );

        return listaUsuarios;
    }

	@Override
	public UsuarioDto listarPorId(Long usuarioID) {
		
		User u = usuarioRepository.findById(usuarioID).get();
		
		return UsuarioDto.builder()
                .id(u.getId())
                .username(u.getUsername())
                .tercero(u.getTercero())
                .build();
	}

	@Override
	public Optional<User> listarUsuarioPorId(Long usuarioID) {
		return usuarioRepository.findById(usuarioID);
	}

}
