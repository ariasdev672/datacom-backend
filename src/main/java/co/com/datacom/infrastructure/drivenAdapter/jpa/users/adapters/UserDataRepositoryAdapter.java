package co.com.datacom.infrastructure.drivenAdapter.jpa.users.adapters;

import co.com.datacom.domain.models.user.User;
import co.com.datacom.domain.models.user.gateway.UserRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.users.mappers.UserDataMapper;
import co.com.datacom.repository.UsuarioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
public class UserDataRepositoryAdapter implements UserRepository {

    private final UsuarioRepository usuarioRepository;

    public UserDataRepositoryAdapter(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Optional<User> findById(Long id) {
        return usuarioRepository.findById(id).map(UserDataMapper::toEntity);
    }

    @Override
    public List<User> findAll() {
        return usuarioRepository.findAll().stream()
                .map(UserDataMapper::toEntity)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return usuarioRepository.findByUsername(username).map(UserDataMapper::toEntity);
    }
} 