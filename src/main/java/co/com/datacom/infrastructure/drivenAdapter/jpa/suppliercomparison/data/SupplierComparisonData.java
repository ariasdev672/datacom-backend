package co.com.datacom.infrastructure.drivenAdapter.jpa.suppliercomparison.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;

@Entity
@Table(name = "sp_supplier_comparison")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class SupplierComparisonData extends AuditField implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name = "code", length = 40)
    private String code;

    @Column(name = "updated_at_iso", length = 40)
    private String updatedAtIso;

    @Column(name = "payload_json", columnDefinition = "LONGTEXT", nullable = false)
    private String payloadJson;
}
