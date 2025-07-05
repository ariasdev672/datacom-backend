package co.com.datacom.domain.usecase.user;

import co.com.datacom.domain.models.user.User;
import co.com.datacom.domain.models.user.gateway.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RequiredArgsConstructor
public class GetAllUsersUseCase {
    private final UserRepository userRepository;
    private static final Logger log = LoggerFactory.getLogger(GetAllUsersUseCase.class);

    public List<User> execute(){
        log.info("Obteniendo todos los usuarios del sistema");
        List<User> users = userRepository.findAll();
        log.info("Usuarios encontrados: {}", users.size());
        return users;
    }
} 