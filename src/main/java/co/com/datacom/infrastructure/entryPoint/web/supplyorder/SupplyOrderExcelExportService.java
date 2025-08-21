package co.com.datacom.infrastructure.entryPoint.web.supplyorder;

import co.com.datacom.domain.models.supplyorder.ShippingAddress;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.SupplyOrderDetail;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrderByIdUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Slf4j
@Service
@RequiredArgsConstructor
public class SupplyOrderExcelExportService {

    private final GetSupplyOrderByIdUseCase getSupplyOrderByIdUseCase;

    public byte[] exportToExcel(String orderId) {
        try {
            SupplyOrder order = getSupplyOrderByIdUseCase.execute(orderId);

            ClassPathResource template = new ClassPathResource("formato_ocs.xls");
            try (InputStream is = template.getInputStream(); Workbook workbook = new HSSFWorkbook(is)) {
                // 1) Rellenar tabla de detalles (multiples filas)
                fillDetailsTable(workbook, order.getDetails());

                // 2) Reemplazar placeholders de valores simples (incluye proyectos)
                Map<String, String> placeholders = buildPlaceholders(order);
                replacePlaceholders(workbook, placeholders);

                try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
                    workbook.write(baos);
                    return baos.toByteArray();
                }
            }
        } catch (Exception e) {
            log.error("Error exporting SupplyOrder to Excel: {}", e.getMessage(), e);
            throw new IllegalStateException("No fue posible exportar la orden de abastecimiento", e);
        }
    }

    private Map<String, String> buildPlaceholders(SupplyOrder order) {
        Map<String, String> map = new HashMap<>();

        put(map, "{{ORDER_ID}}", order.getId());
        put(map, "{{ORDER_CODE}}", order.getCode());
        put(map, "{{ORDER_DESCRIPTION}}", order.getDescription());
        put(map, "{{ORDER_WARRANTY}}", order.getWarranty());
        put(map, "{{ORDER_OWNER_USER_ID}}", order.getOwnerUserId());
        put(map, "{{ORDER_NOTES}}", order.getNotes());
        put(map, "{{ORDER_SUBDIRECCION}}", order.getSubdireccion());

        // Approval level
        put(map, "{{APPROVAL_LEVEL}}", order.getApprovalLevelDescription());

        // Supplier
        /*
         * SupplierInfo supplier = order.getSupplier();
         * if (supplier != null) {
         * put(map, "{{SUPPLIER_NAME}}", supplier.getName());
         * put(map, "{{SUPPLIER_NIT}}", supplier.getNit());
         * put(map, "{{SUPPLIER_CONTACT}}", supplier.getContactName());
         * put(map, "{{SUPPLIER_EMAIL}}", supplier.getEmail());
         * put(map, "{{SUPPLIER_PHONE}}", supplier.getPhone());
         * put(map, "{{SUPPLIER_ADDRESS}}", supplier.getAddress());
         * }
         */

        // Shipping
        ShippingAddress shipping = order.getShippingAddress();
        if (shipping != null) {
            put(map, "{{SHIP_ADDRESS}}", shipping.getAddress());
            put(map, "{{SHIP_CONTACT}}", shipping.getContact());
            put(map, "{{SHIP_CELLPHONE}}", shipping.getCellphone());
            put(map, "{{SHIP_CITY}}", shipping.getCiudad());
            put(map, "{{SHIP_DEPARTMENT}}", shipping.getDepartamento());
            put(map, "{{SHIP_DELIVERY_DATE}}", formatCalendar(shipping.getDeliveryDate()));
        }

        // Projects / Plan Items (concatenados)
        if (order.getPlanItems() != null && !order.getPlanItems().isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < order.getPlanItems().size(); i++) {
                co.com.datacom.domain.models.supplyorder.SupplyOrderPlanItem item = order.getPlanItems().get(i);
                String desc = item.getPlanItemDescription() != null ? item.getPlanItemDescription()
                        : item.getPlanItemId();
                sb.append(desc);
                if (item.getAllocatedAmount() != null) {
                    sb.append(" (" + item.getAllocatedAmount().toPlainString() + ")");
                }
                if (i < order.getPlanItems().size() - 1) {
                    sb.append("\n");
                }
            }
            put(map, "{{ORDER_PROJECTS}}", sb.toString());
        }

        // Totals
        BigDecimal total = order.calculateTotal();
        put(map, "{{ORDER_TOTAL}}", total != null ? total.toPlainString() : null);

        // Compatibilidad: si la plantilla sólo tiene placeholders indexados para 1 fila
        List<SupplyOrderDetail> details = order.getDetails();
        if (details != null && !details.isEmpty()) {
            SupplyOrderDetail d0 = details.get(0);
            put(map, "{{DETAIL_1_NAME}}", d0.getProductName());
            put(map, "{{DETAIL_1_QTY}}", String.valueOf(d0.getQuantity()));
            put(map, "{{DETAIL_1_UNIT}}", d0.getUnit());
            put(map, "{{DETAIL_1_UNIT_PRICE}}", d0.getUnitPrice() != null ? d0.getUnitPrice().toPlainString() : null);
            put(map, "{{DETAIL_1_TOTAL}}", d0.total() != null ? d0.total().toPlainString() : null);
        }

        return map;
    }

    private void replacePlaceholders(Workbook workbook, Map<String, String> placeholders) {
        for (int s = 0; s < workbook.getNumberOfSheets(); s++) {
            Sheet sheet = workbook.getSheetAt(s);
            for (Row row : sheet) {
                for (Cell cell : row) {
                    if (cell.getCellType() == org.apache.poi.ss.usermodel.CellType.STRING) {
                        String text = cell.getStringCellValue();
                        String replaced = replaceInText(text, placeholders);
                        if (!Objects.equals(text, replaced)) {
                            cell.setCellValue(replaced);
                        }
                    }
                }
            }
        }
    }

    private String replaceInText(String text, Map<String, String> placeholders) {
        String result = text;
        for (Map.Entry<String, String> entry : placeholders.entrySet()) {
            if (entry.getValue() == null) {
                continue;
            }
            if (result.contains(entry.getKey())) {
                result = result.replace(entry.getKey(), entry.getValue());
            }
        }
        return result;
    }

    private void put(Map<String, String> map, String key, String value) {
        if (value != null) {
            map.put(key, value);
        }
    }

    private String formatCalendar(Calendar calendar) {
        if (calendar == null)
            return null;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(calendar.getTime());
    }

    /**
     * Rellena dinámicamente la tabla de detalles duplicando una fila plantilla que
     * contenga
     * placeholders sin índice: {{DETAIL_NAME}}, {{DETAIL_QTY}}, {{DETAIL_UNIT}},
     * {{DETAIL_UNIT_PRICE}}, {{DETAIL_TOTAL}}
     */
    private void fillDetailsTable(Workbook workbook, List<SupplyOrderDetail> details) {
        if (details == null || details.isEmpty()) {
            return;
        }

        final String NAME = "{{DETAIL_NAME}}";
        final String QTY = "{{DETAIL_QTY}}";
        final String UNIT = "{{DETAIL_UNIT}}";
        final String PRICE = "{{DETAIL_UNIT_PRICE}}";
        final String TOTAL = "{{DETAIL_TOTAL}}";

        for (int s = 0; s < workbook.getNumberOfSheets(); s++) {
            Sheet sheet = workbook.getSheetAt(s);

            // Buscar fila plantilla con placeholders de detalle
            int templateRowIndex = -1;
            Row templateRow = null;
            for (Row row : sheet) {
                for (Cell cell : row) {
                    if (cell.getCellType() == org.apache.poi.ss.usermodel.CellType.STRING) {
                        String text = cell.getStringCellValue();
                        if (text != null && (text.contains(NAME) || text.contains(QTY) || text.contains(UNIT)
                                || text.contains(PRICE) || text.contains(TOTAL))) {
                            templateRowIndex = row.getRowNum();
                            templateRow = row;
                            break;
                        }
                    }
                }
                if (templateRowIndex >= 0)
                    break;
            }

            if (templateRowIndex < 0 || templateRow == null) {
                // No hay fila plantilla en esta hoja
                continue;
            }

            // Snapshot del contenido original de la fila plantilla (placeholders) y estilos
            short lastCellNum = templateRow.getLastCellNum();
            String[] templateTexts = new String[lastCellNum];
            org.apache.poi.ss.usermodel.CellStyle[] templateStyles = new org.apache.poi.ss.usermodel.CellStyle[lastCellNum];
            for (int c = 0; c < lastCellNum; c++) {
                Cell tc = templateRow.getCell(c);
                if (tc != null) {
                    templateStyles[c] = tc.getCellStyle();
                    if (tc.getCellType() == org.apache.poi.ss.usermodel.CellType.STRING) {
                        templateTexts[c] = tc.getStringCellValue();
                    } else {
                        templateTexts[c] = null;
                    }
                } else {
                    templateStyles[c] = null;
                    templateTexts[c] = null;
                }
            }

            // Para cada detalle, crear/usar fila y setear valores con base en snapshot
            for (int i = 0; i < details.size(); i++) {
                int targetRowIndex = templateRowIndex + i;

                Row currentRow;
                if (i == 0) {
                    currentRow = templateRow; // reutiliza la fila plantilla para el primer detalle
                } else {
                    // Insertar nueva fila debajo, desplazando las existentes
                    sheet.shiftRows(targetRowIndex, sheet.getLastRowNum(), 1, true, false);
                    currentRow = sheet.createRow(targetRowIndex);
                    currentRow.setHeight(templateRow.getHeight());
                }

                SupplyOrderDetail d = details.get(i);

                for (int c = 0; c < lastCellNum; c++) {
                    Cell cell = currentRow.getCell(c);
                    if (cell == null) {
                        cell = currentRow.createCell(c);
                    }
                    if (templateStyles[c] != null) {
                        cell.setCellStyle(templateStyles[c]);
                    }

                    String base = templateTexts[c];
                    if (base == null) {
                        cell.setBlank();
                        continue;
                    }

                    String replaced = base;
                    replaced = replaced.replace(NAME, safe(d.getProductName()));
                    replaced = replaced.replace(QTY, String.valueOf(d.getQuantity()));
                    replaced = replaced.replace(UNIT, safe(d.getUnit()));
                    replaced = replaced.replace(PRICE,
                            d.getUnitPrice() != null ? d.getUnitPrice().toPlainString() : "");
                    replaced = replaced.replace(TOTAL, d.total() != null ? d.total().toPlainString() : "");
                    cell.setCellValue(replaced);
                }
            }
        }
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }
}
