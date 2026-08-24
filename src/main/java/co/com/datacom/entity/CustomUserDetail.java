package co.com.datacom.entity;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.GrantedAuthority;
import java.util.Collection;

public class CustomUserDetail extends User {
    private final String tenant;
    private final Long userId;

    public CustomUserDetail(
            String username,
            String password,
            boolean enabled,
            boolean accountNonExpired,
            boolean credentialsNonExpired,
            boolean accountNonLocked,
            Collection<? extends GrantedAuthority> authorities,
            String tenant,
            Long userId
    ) {
        super(
                username,
                password,
                enabled,
                accountNonExpired,
                credentialsNonExpired,
                accountNonLocked,
                authorities
        );
        this.tenant = tenant;
        this.userId = userId;
    }

    public String getTenant() {
        return tenant;
    }

    public Long getUserId() {
        return userId;
    }
}
