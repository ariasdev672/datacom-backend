package co.com.datacom.domain.models.user.gateway;

import co.com.datacom.domain.models.user.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(Long id);
    List<User> findAll();
    Optional<User> findByUsername(String username);
} 