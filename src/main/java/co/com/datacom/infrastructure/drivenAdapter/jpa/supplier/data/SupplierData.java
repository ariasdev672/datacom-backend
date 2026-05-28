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
import java.time.LocalDate;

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

    @Column(name = "ally_type", length = 30)
    private String allyType; // SUPPLIER, CONTRACTOR

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Column(name = "gender", length = 20)
    private String gender; // MALE, FEMALE, OTHER

    @Column(name = "institutional_email", length = 150)
    private String institutionalEmail;

    @Column(name = "municipality_code", length = 20)
    private String municipalityCode;

    @Column(name = "department_code", length = 20)
    private String departmentCode;

    @Column(name = "local_labor")
    private Boolean localLabor;
}
