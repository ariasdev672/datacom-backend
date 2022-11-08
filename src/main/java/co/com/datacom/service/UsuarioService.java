package co.com.datacom.service;

import co.com.datacom.dto.UsuarioDto;
import co.com.datacom.entity.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    public Usuario autenticar();

    public Long registrar(Usuario usuario);

    public List<UsuarioDto> listaUsuarios();
    
    public UsuarioDto listarPorId(Long usuarioID);
    
    public Optional<Usuario> listarUsuarioPorId(Long usuarioID);


}
