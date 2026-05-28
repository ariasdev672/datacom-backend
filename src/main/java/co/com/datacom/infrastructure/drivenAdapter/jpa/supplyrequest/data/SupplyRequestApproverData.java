package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.data;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "supply_request_approvers")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyRequestApproverData {

    @Id
    @Column(name = "id", length = 50)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supply_request_id", nullable = false)
    private SupplyRequestData supplyRequestData;

    @Column(name = "usuario", length = 100)
    private String usuario;

    @Column(name = "rol", length = 100)
    private String rol;

    @Column(name = "email", length = 150)
    private String email;
}
