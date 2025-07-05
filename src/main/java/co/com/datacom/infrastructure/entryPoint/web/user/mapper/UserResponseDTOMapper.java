package co.com.datacom.infrastructure.entryPoint.web.user.mapper;

import co.com.datacom.domain.models.user.User;
import co.com.datacom.infrastructure.entryPoint.web.user.dto.UserResponseDTO;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class UserResponseDTOMapper {
    
    public static UserResponseDTO toDTO(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .tenant(user.getTenant())
                .email(user.getEmail())
                .nombreCompleto(user.getNombreCompleto())
                .roles(user.getRoles())
                .estado(user.getEstado())
                .build();
    }
} 