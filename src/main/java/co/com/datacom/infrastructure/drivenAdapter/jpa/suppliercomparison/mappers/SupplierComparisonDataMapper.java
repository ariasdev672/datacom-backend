package co.com.datacom.infrastructure.drivenAdapter.jpa.suppliercomparison.mappers;

import co.com.datacom.infrastructure.drivenAdapter.jpa.suppliercomparison.data.SupplierComparisonData;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.experimental.UtilityClass;

import java.util.LinkedHashMap;
import java.util.Map;

@UtilityClass
public class SupplierComparisonDataMapper {
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
    private static final TypeReference<Map<String, Object>> MAP_TYPE = new TypeReference<>() {
    };

    public static SupplierComparisonData toData(Map<String, Object> comparison) {
        if (comparison == null) {
            return null;
        }

        String id = asString(comparison.get("id"));
        String code = asString(comparison.get("code"));
        String updatedAt = asString(comparison.get("updatedAt"));
        if (updatedAt == null || updatedAt.isBlank()) {
            updatedAt = asString(comparison.get("createdAt"));
        }

        return SupplierComparisonData.builder()
                .id(id)
                .code(code)
                .updatedAtIso(updatedAt)
                .payloadJson(writeJson(comparison))
                .build();
    }

    public static Map<String, Object> toDomain(SupplierComparisonData data) {
        if (data == null) {
            return null;
        }
        Map<String, Object> parsed = readJson(data.getPayloadJson());
        if (parsed == null) {
            parsed = new LinkedHashMap<>();
        }
        if (data.getId() != null) {
            parsed.put("id", data.getId());
        }
        if (data.getCode() != null) {
            parsed.put("code", data.getCode());
        }
        return parsed;
    }

    private static String writeJson(Map<String, Object> comparison) {
        try {
            return OBJECT_MAPPER.writeValueAsString(comparison);
        } catch (Exception e) {
            throw new IllegalStateException("No fue posible serializar la comparación de proveedores", e);
        }
    }

    private static Map<String, Object> readJson(String payloadJson) {
        if (payloadJson == null || payloadJson.isBlank()) {
            return new LinkedHashMap<>();
        }
        try {
            return OBJECT_MAPPER.readValue(payloadJson, MAP_TYPE);
        } catch (Exception e) {
            throw new IllegalStateException("No fue posible deserializar la comparación de proveedores", e);
        }
    }

    private static String asString(Object value) {
        return value == null ? null : String.valueOf(value);
    }
}
