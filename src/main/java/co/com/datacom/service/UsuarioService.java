package co.com.datacom.service;

import co.com.datacom.dto.UsuarioDto;
import co.com.datacom.entity.User;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    public User autenticar();

    public Long registrar(User usuario);

    public List<UsuarioDto> listaUsuarios();
    
    public UsuarioDto listarPorId(Long usuarioID);
    
    public Optional<User> listarUsuarioPorId(Long usuarioID);


}
