package co.com.datacom.domain.models.supplier;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;

@Data
@Builder(toBuilder = true)
public class Supplier {
    private final String id;
    private final String nit;
    private final String name;
    private final String address;
    private final String phone;
    private final String email;
    private final String contactName;
    private final AllyType allyType;
    private final LocalDate birthDate;
    private final Gender gender;
    private final String institutionalEmail;
    private final String municipalityCode;
    private final String departmentCode;
    private final Boolean localLabor;

}
