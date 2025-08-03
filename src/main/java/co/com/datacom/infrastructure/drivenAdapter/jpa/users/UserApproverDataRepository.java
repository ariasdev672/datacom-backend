package co.com.datacom.infrastructure.drivenAdapter.jpa.users;

import co.com.datacom.infrastructure.drivenAdapter.jpa.users.data.UserApproverData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserApproverDataRepository extends JpaRepository<UserApproverData, String> {
    
    /**
     * Busca aprobador por usuario y rol específico
     */
    @Query("SELECT ua FROM UserApproverData ua WHERE ua.userId = :userId AND ua.approverRole = :role AND ua.active = true")
    Optional<UserApproverData> findByUserIdAndRole(@Param("userId") String userId, @Param("role") String role);
    
    /**
     * Busca todos los aprobadores de un usuario activos
     */
    @Query("SELECT ua FROM UserApproverData ua WHERE ua.userId = :userId AND ua.active = true")
    List<UserApproverData> findByUserIdAndActive(@Param("userId") String userId);
    
    /**
     * Busca todos los aprobadores de un usuario para roles específicos
     */
    @Query("SELECT ua FROM UserApproverData ua WHERE ua.userId = :userId AND ua.approverRole IN :roles AND ua.active = true")
    List<UserApproverData> findByUserIdAndRoles(@Param("userId") String userId, @Param("roles") List<String> roles);
} 