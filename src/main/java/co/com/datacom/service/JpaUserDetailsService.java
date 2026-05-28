package co.com.datacom.service;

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

    @Transactional(readOnly = true)
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> userOptional = repository.findByUsername(username);
        if(userOptional.isEmpty()){
            throw new UsernameNotFoundException(String.format("Username %s no existe en el sistema!", username));
        }

        User user = userOptional.orElseThrow();

        List<GrantedAuthority> authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(toSpringAuthority(role.getNombre())))
                .collect(Collectors.toList());

        return new CustomUserDetail(user.getUsername(), user.getPassword(),
                user.getEstado(),
                true,
                true,
                true,
                authorities,
                user.getTenant()
        );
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
