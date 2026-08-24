package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseservice.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "purchase_services")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class PurchaseServiceData extends AuditField {

    @Column(name = "id_quote", length = 36)
    private String idQuote;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "purchase_service_purchasers", joinColumns = @JoinColumn(name = "purchase_service_id"))
    @Column(name = "id_purchaser", length = 36, nullable = false)
    private List<String> purchaserIds = new ArrayList<>();

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "purchase_service_proveedors", joinColumns = @JoinColumn(name = "purchase_service_id"))
    @Column(name = "id_proveedor", length = 36, nullable = false)
    private List<String> supplierIds = new ArrayList<>();

    @OneToMany(mappedBy = "purchaseServiceData", fetch = FetchType.LAZY,
            cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PurchaseServiceProductData> products = new ArrayList<>();

    @Column(name = "updated_at")
    private Date updatedAt;
}
