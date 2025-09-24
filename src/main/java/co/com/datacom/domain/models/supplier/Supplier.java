package co.com.datacom.domain.models.supplier;

import lombok.Builder;
import lombok.Data;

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
}
