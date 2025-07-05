package co.com.datacom.repository;

import co.com.datacom.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String userName);

    User findOneByUsername(String username);
}
