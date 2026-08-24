package co.com.datacom.infrastructure.entryPoint.web.user;

import co.com.datacom.domain.usecase.user.GetAllUsersUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.user.dto.UserResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.user.mapper.UserResponseDTOMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final GetAllUsersUseCase getAllUsersUseCase;
    private final ResponseWriter writer;

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<List<UserResponseDTO>>> getAllUsers(){
        log.info("Iniciando consulta de todos los usuarios");
        List<UserResponseDTO> users = getAllUsersUseCase.execute().stream()
                .map(UserResponseDTOMapper::toDTO)
                .collect(Collectors.toList());
        log.info("Consulta de usuarios completada exitosamente. Total: {}", users.size());
        return writer.http200("Consulta de usuarios exitosa", users);
    }
}
