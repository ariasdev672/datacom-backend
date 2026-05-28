package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.data;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "supply_request_history")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyRequestHistoryData {

    @Id
    @Column(length = 36)
    private String id;

    @Column(name = "supply_request_id", length = 36)
    private String supplyRequestId;

    @Column(name = "estado", length = 50)
    private String estado;

    @Column(name = "nota", columnDefinition = "TEXT")
    private String nota;

    @Column(name = "fecha")
    private LocalDateTime fecha;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supply_request_id", insertable = false, updatable = false)
    private SupplyRequestData supplyRequestData;
}
