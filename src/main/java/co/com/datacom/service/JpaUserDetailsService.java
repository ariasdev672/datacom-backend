package co.com.datacom.service;

import co.com.datacom.domain.models.access.AccessStatus;
import co.com.datacom.domain.models.access.UserAccess;
import co.com.datacom.domain.models.access.gateway.UserAccessRepository;
import co.com.datacom.entity.CustomUserDetail;
import co.com.datacom.entity.User;
import co.com.datacom.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JpaUserDetailsService implements UserDetailsService {
    @Autowired private UsuarioRepository repository;
    @Autowired private UserAccessRepository userAccessRepository;

    @Transactional(readOnly = true)
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UserDetails> legacyUser = findLegacyUser(username);
        if (legacyUser.isPresent()) {
            return legacyUser.get();
        }

        Optional<UserDetails> collaboratorAccess = findCollaboratorAccess(username);
        if (collaboratorAccess.isPresent()) {
            return collaboratorAccess.get();
        }

        throw new UsernameNotFoundException(String.format("Username %s no existe en el sistema!", username));
    }

    private Optional<UserDetails> findLegacyUser(String username) {
        Optional<User> userOptional = repository.findByUsername(username);
        if (userOptional.isEmpty() && username != null) {
            userOptional = repository.findByUsername(username.trim().toLowerCase());
        }
        if (userOptional.isEmpty()) {
            return Optional.empty();
        }

        User user = userOptional.get();
        List<GrantedAuthority> authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(toSpringAuthority(role.getNombre())))
                .collect(Collectors.toList());

        return Optional.of(new CustomUserDetail(
                user.getUsername(),
                user.getPassword(),
                user.getEstado(),
                true,
                true,
                true,
                authorities,
                user.getTenant(),
                user.getId()
        ));
    }

    private Optional<UserDetails> findCollaboratorAccess(String username) {
        if (username == null || username.isBlank()) {
            return Optional.empty();
        }

        Optional<UserAccess> accessOptional = userAccessRepository.findByUsername(username.trim().toLowerCase());
        if (accessOptional.isEmpty()) {
            return Optional.empty();
        }

        UserAccess access = accessOptional.get();
        boolean enabled = Boolean.TRUE.equals(access.getActive())
                && access.getAccessStatus() != AccessStatus.BLOCKED;

        List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_USER"));

        return Optional.of(new CustomUserDetail(
                access.getUsername(),
                access.getPasswordHash(),
                enabled,
                true,
                true,
                true,
                authorities,
                null,
                access.getId()
        ));
    }

    /** Spring interpreta {@code hasRole("X")} como authority {@code ROLE_X}. */
    private static String toSpringAuthority(String nombreRol) {
        if (nombreRol == null || nombreRol.isBlank()) {
            return "ROLE_USER";
        }
        String n = nombreRol.trim();
        if (n.startsWith("ROLE_")) {
            return n;
        }
        return "ROLE_" + n;
    }
}
