package co.com.datacom.service.impl;

import co.com.datacom.dto.UsuarioDto;
import co.com.datacom.entity.Departamento;
import co.com.datacom.entity.Municipio;
import co.com.datacom.entity.Parametro;
import co.com.datacom.entity.Role;
import co.com.datacom.entity.Tercero;
import co.com.datacom.entity.User;
import co.com.datacom.repository.ITerceroRepository;
import co.com.datacom.repository.ParametroRepository;
import co.com.datacom.repository.UsuarioRepository;
import co.com.datacom.service.UsuarioService;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UsuarioServiceImpl implements UsuarioService {


   @Autowired
   private UsuarioRepository usuarioRepository;
   
   @Autowired
   private ITerceroRepository terceroRepository;

   @PersistenceContext
   private EntityManager entityManager;
   
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User autenticar() {
        return null;
    }

    @Transactional
    @Override
    public Long registrar(User usuario) {
       try{
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
       Tercero t = usuario.getTercero();

       if (t.getTipoIdentificacion() != null && t.getTipoIdentificacion().getId() != null) {
           t.setTipoIdentificacion(entityManager.getReference(Parametro.class, t.getTipoIdentificacion().getId()));
       }
       if (t.getDepartamento() != null && t.getDepartamento().getId() != null) {
           t.setDepartamento(entityManager.getReference(Departamento.class, t.getDepartamento().getId()));
       }
       if (t.getCiudad() != null && t.getCiudad().getId() != null) {
           t.setCiudad(entityManager.getReference(Municipio.class, t.getCiudad().getId()));
       }

       entityManager.persist(t);
       usuario.setTercero(t);

       if (usuario.getRoles() != null && !usuario.getRoles().isEmpty()) {
           List<Role> managedRoles = new ArrayList<>();
           for (Role r : usuario.getRoles()) {
               if (r.getId() != null) {
                   managedRoles.add(entityManager.getReference(Role.class, r.getId()));
               }
           }
           usuario.setRoles(managedRoles);
       }

       entityManager.persist(usuario);

       return usuario.getId();
    } catch (DataIntegrityViolationException e) {
       log.error("Error de integridad de datos al registrar usuario: {}", e.getMessage());
       throw new RuntimeException("Error de integridad de datos al registrar usuario");
} catch (Exception e) {
       log.error("Error al registrar usuario: {}", e.getMessage());
       throw new RuntimeException("Error al registrar usuario");
}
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
                                .tercero(user.getTercero())
                                .rol(user.getRoles() != null && !user.getRoles().isEmpty() ? user.getRoles().get(0) : null)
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
        try{
            return usuarioRepository.findById(usuarioID);
        } catch (Exception e) {
            log.error("Error al listar usuario por id: {}", e.getMessage());
            throw new RuntimeException("Error al listar usuario por id");
        }
	}

}
