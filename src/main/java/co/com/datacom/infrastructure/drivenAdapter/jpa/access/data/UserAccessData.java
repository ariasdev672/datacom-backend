package co.com.datacom.infrastructure.drivenAdapter.jpa.access.data;

import co.com.datacom.domain.models.access.AccessStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entidad JPA persistente para la tabla user_access.
 *
 * Notas:
 * - Usa Long autoincremental (decisión técnica del módulo de acceso).
 * - El collaboratorId apunta a colaboradores.id (String UUID en el modelo existente).
 * - Indexes únicos en username y collaboratorId garantizan integridad a nivel de BD.
 */
@Entity
@Table(
        name = "user_access",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_user_access_username", columnNames = "username"),
                @UniqueConstraint(name = "uk_user_access_collaborator", columnNames = "collaborator_id")
        }
)
@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class UserAccessData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "collaborator_id", nullable = false, length = 36)
    private String collaboratorId;

    @Column(name = "username", nullable = false, length = 80)
    private String username;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "access_token", length = 50)
    private String accessToken;

    @Column(name = "active", nullable = false)
    private Boolean active;

    @Column(name = "force_password_change", nullable = false)
    private Boolean forcePasswordChange;

    @Column(name = "send_welcome_email", nullable = false)
    private Boolean sendWelcomeEmail;

    @Column(name = "require_mfa", nullable = false)
    private Boolean requireMfa;

    @Enumerated(EnumType.STRING)
    @Column(name = "access_status", nullable = false, length = 20)
    private AccessStatus accessStatus;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "created_by", length = 36)
    private String createdBy;

    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    @Column(name = "token_generated_at")
    private LocalDateTime tokenGeneratedAt;

    @PrePersist
    public void prePersist() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
        if (this.active == null) this.active = Boolean.TRUE;
        if (this.forcePasswordChange == null) this.forcePasswordChange = Boolean.TRUE;
        if (this.sendWelcomeEmail == null) this.sendWelcomeEmail = Boolean.FALSE;
        if (this.requireMfa == null) this.requireMfa = Boolean.FALSE;
        if (this.accessStatus == null) this.accessStatus = AccessStatus.ACTIVE;
    }
}
