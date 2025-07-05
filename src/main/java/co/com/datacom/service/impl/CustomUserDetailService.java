package co.com.datacom.service.impl;

import co.com.datacom.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class CustomUserDetailService {

    @Autowired
    private UsuarioRepository usuarioRepository;

}
