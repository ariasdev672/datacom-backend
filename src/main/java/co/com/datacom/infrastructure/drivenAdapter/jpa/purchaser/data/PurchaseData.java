package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaser.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Entity
@Table(name = "purchasers")
public class PurchaseData extends AuditField {

    @Column(nullable = false, length = 255)
    private String comprador;

    @Column(length = 50)
    private String nit;

    @Column(length = 100)
    private String ciudad;

    @Column(length = 100)
    private String despacho;

    @Column(length = 255)
    private String direccion;
}
