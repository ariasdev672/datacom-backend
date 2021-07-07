package co.com.datacom.service;

import co.com.datacom.dto.UsuarioDto;
import co.com.datacom.entity.Usuario;

import java.util.List;

public interface UsuarioService {
    public Usuario autenticar();

    public Long registrar(Usuario usuario);

    public List<UsuarioDto> listaUsuarios();


}
