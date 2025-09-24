package co.com.datacom.infrastructure.drivenAdapter.jpa.supplier.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;

@Entity
@Table(name = "sp_suppliers")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class SupplierData extends AuditField implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name = "nit", nullable = false, unique = true, length = 50)
    private String nit;

    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Column(name = "address", length = 300)
    private String address;

    @Column(name = "phone", length = 50)
    private String phone;

    @Column(name = "email", length = 150)
    private String email;

    @Column(name = "contact_name", length = 150)
    private String contactName;
}
