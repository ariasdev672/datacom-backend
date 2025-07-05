package co.com.datacom.infrastructure.drivenAdapter.jpa.users.mappers;

import co.com.datacom.domain.models.user.User;
import co.com.datacom.entity.Role;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class UserDataMapper {
    
    public static User toEntity(co.com.datacom.entity.User userEntity) {
        List<String> roleNames = userEntity.getRoles() != null 
                ? userEntity.getRoles().stream()
                    .map(Role::getNombre)
                    .collect(Collectors.toList())
                : List.of();

        return User.builder()
                .id(userEntity.getId())
                .username(userEntity.getUsername())
                .tenant(userEntity.getTenant())
                .email(userEntity.getEmail())
                .nombreCompleto(userEntity.getNombreTercero())
                .roles(roleNames)
                .estado(userEntity.getEstado())
                .build();
    }
} 