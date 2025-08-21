package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SupplierData {
    @Column(name = "supplier_id")
    private String supplierId;
    @Column(name = "supplier_name")
    private String name;
    @Column(name = "supplier_nit")
    private String nit;
    @Column(name = "supplier_contact_name")
    private String contactName;
    @Column(name = "supplier_email")
    private String email;
    @Column(name = "supplier_phone")
    private String phone;
    @Column(name = "supplier_address")
    private String address;
}
