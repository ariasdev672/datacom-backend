package co.com.datacom.infrastructure.drivenAdapter.jpa.users.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;

@Entity
@Table(name = "sp_user_approver")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class UserApproverData extends AuditField implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name = "user_id", nullable = false, length = 36)
    private String userId;

    @Column(name = "approver_user_id", nullable = false, length = 36)
    private String approverUserId;

    @Column(name = "approver_role", nullable = false, length = 50)
    private String approverRole; // LIDER, SUBDIRECTOR_A_CARGO, SUBDIRECTOR_ADMINISTRATIVO

    @Column(name = "approver_name", nullable = false, length = 150)
    private String approverName;

    @Column(name = "approver_email", nullable = false, length = 255)
    private String approverEmail;

    @Column(name = "active", columnDefinition = "tinyint(1) default 1")
    private boolean active = true;
} 