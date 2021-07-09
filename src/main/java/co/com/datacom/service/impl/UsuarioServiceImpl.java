package co.com.datacom.service.impl;

import co.com.datacom.dto.UsuarioDto;
import co.com.datacom.entity.Tercero;
import co.com.datacom.entity.Usuario;
import co.com.datacom.repository.ITerceroRepository;
import co.com.datacom.repository.UsuarioRepository;
import co.com.datacom.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

@Service
public class UsuarioServiceImpl implements UsuarioService {


   @Autowired
   private UsuarioRepository usuarioRepository;
   
   @Autowired
   private ITerceroRepository terceroRepository;
   
    @Autowired
    private BCryptPasswordEncoder bcrypt;

    @Override
    public Usuario autenticar() {
        return null;
    }

    @Transactional
    @Override
    public Long registrar(Usuario usuario) {
       usuario.setPassword(bcrypt.encode(usuario.getPassword()));
       Tercero t = usuario.getTercero();
       usuario.getTercero().setId(terceroRepository.save(t).getId());
    	   
        return usuarioRepository.save(usuario).getId();
    }

    @Override
    public List<UsuarioDto> listaUsuarios() {
       List<UsuarioDto> listaUsuarios = new ArrayList<>();
        usuarioRepository.findAll().forEach( user->
                listaUsuarios.add(new UsuarioDto(user.getId(), user.getUsername(),user.getTercero(), user.getRol()))
        );

        return listaUsuarios;
    }

	@Override
	public UsuarioDto listarPorId(Long usuarioID) {
		
		Usuario u = usuarioRepository.findById(usuarioID).get();
		
		return new UsuarioDto(u.getId(), u.getUsername(), u.getTercero(), u.getRol());
	}

	@Override
	public Optional<Usuario> listarUsuarioPorId(Long usuarioID) {
		return usuarioRepository.findById(usuarioID);
	}

}
