package co.com.datacom.infrastructure.entryPoint.web.supplyorder;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;
import co.com.datacom.domain.models.purchaseorder.PurchaseOrderDetail;
import co.com.datacom.domain.models.shared.SupplierInfo;
import co.com.datacom.domain.models.supplyorder.ShippingAddress;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.SupplyOrderDetail;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Slf4j
@Service
@RequiredArgsConstructor
public class SupplyOrderExcelExportService {

    private final AmountInWordsService amountInWordsService = new AmountInWordsService();

    public byte[] exportToExcel(PurchaseOrderDetail purchaseOrderDetail) {
        try {
            ClassPathResource template = new ClassPathResource("formato_ocs.xls");
            try (InputStream is = template.getInputStream(); Workbook workbook = new HSSFWorkbook(is)) {
                // 1) Rellenar tabla de detalles (multiples filas)
                fillDetailsTable(workbook, purchaseOrderDetail.getPurchaseOrder().getItems());

                // 2) Reemplazar placeholders de valores simples (incluye proyectos)
                Map<String, String> placeholders = buildPlaceholders(purchaseOrderDetail);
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

    private Map<String, String> buildPlaceholders(PurchaseOrderDetail purchaseOrderDetail) {
        Map<String, String> map = new HashMap<>();
        SupplyOrder supplyOrder = purchaseOrderDetail.getSupplyOrder();
        PurchaseOrder purchaseOrder = purchaseOrderDetail.getPurchaseOrder();
        SupplierInfo supplierInfo = purchaseOrderDetail.getSupplier();

        put(map, "{{ORDER_ID}}", purchaseOrder.getId());
        put(map, "{{ORDER_CODE}}", purchaseOrder.getCode());
        put(map, "{{ORDER_DESCRIPTION}}", supplyOrder.getDescription());
        put(map, "{{ORDER_WARRANTY}}", supplyOrder.getWarranty());
        put(map, "{{ORDER_OWNER_USER_ID}}", supplyOrder.getOwnerUserId());
        put(map, "{{ORDER_NOTES}}", supplyOrder.getNotes());
        put(map, "{{ORDER_SUBDIRECCION}}", supplyOrder.getSubdireccion());

        // Approval level
        put(map, "{{APPROVAL_LEVEL}}", supplyOrder.getApprovalLevelDescription());

        // Supplier

        if (supplierInfo != null) {
            put(map, "{{SUPPLIER_NAME}}", supplierInfo.getName());
            put(map, "{{SUPPLIER_NIT}}", supplierInfo.getNit());
            put(map, "{{SUPPLIER_CONTACT}}", supplierInfo.getContactName());
            put(map, "{{SUPPLIER_EMAIL}}", supplierInfo.getEmail());
            put(map, "{{SUPPLIER_PHONE}}", supplierInfo.getPhone());
            put(map, "{{SUPPLIER_ADDRESS}}", supplierInfo.getAddress());
        }

        // Shipping
        ShippingAddress shipping = supplyOrder.getShippingAddress();
        if (shipping != null) {
            put(map, "{{SHIP_ADDRESS}}", shipping.getAddress());
            put(map, "{{SHIP_CONTACT}}", shipping.getContact());
            put(map, "{{SHIP_CELLPHONE}}", shipping.getCellphone());
            put(map, "{{SHIP_CITY}}", shipping.getCiudad());
            put(map, "{{SHIP_DEPARTMENT}}", shipping.getDepartamento());
            put(map, "{{SHIP_DELIVERY_DATE}}", formatCalendar(shipping.getDeliveryDate()));
        }

        // Projects / Plan Items (concatenados)
        if (supplyOrder.getPlanItems() != null && !supplyOrder.getPlanItems().isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < supplyOrder.getPlanItems().size(); i++) {
                co.com.datacom.domain.models.supplyorder.SupplyOrderPlanItem item = supplyOrder.getPlanItems().get(i);
                String desc = item.getPlanItemDescription() != null ? item.getPlanItemDescription()
                        : item.getPlanItemId();
                sb.append(desc);
                if (item.getAllocatedAmount() != null) {
                    sb.append(" (" + formatDecimal(item.getAllocatedAmount()) + ")");
                }
                if (i < supplyOrder.getPlanItems().size() - 1) {
                    sb.append("\n");
                }
            }
            put(map, "{{ORDER_PROJECTS}}", sb.toString());
        }

        // Totals
        BigDecimal total = purchaseOrder.calculateTotal();
        put(map, "{{ORDER_TOTAL}}", total != null ? formatDecimal(total) : null);
        // Total en letras
        put(map, "{{ORDER_VALOR_LETRA}}", total != null ? amountInWordsService.toSpanishWords(total) : null);

        // Compatibilidad: si la plantilla sólo tiene placeholders indexados para 1 fila
        List<SupplyOrderDetail> details = purchaseOrder.getItems();
        if (details != null && !details.isEmpty()) {
            SupplyOrderDetail d0 = details.get(0);
            put(map, "{{DETAIL_1_NAME}}", d0.getProductName());
            put(map, "{{DETAIL_1_QTY}}", String.valueOf(d0.getQuantity()));
            put(map, "{{DETAIL_1_UNIT}}", d0.getUnit());
            put(map, "{{DETAIL_1_UNIT_PRICE}}", d0.getUnitPrice() != null ? formatDecimal(d0.getUnitPrice()) : null);
            put(map, "{{DETAIL_1_TOTAL}}", d0.total() != null ? formatDecimal(d0.total()) : null);
        }

        return map;
    }

    private void replacePlaceholders(Workbook workbook, Map<String, String> placeholders) {
        org.apache.poi.ss.usermodel.CellStyle decimalStyle = createDecimalStyle(workbook);
        org.apache.poi.ss.usermodel.CellStyle integerStyle = createIntegerStyle(workbook);
        for (int s = 0; s < workbook.getNumberOfSheets(); s++) {
            Sheet sheet = workbook.getSheetAt(s);
            for (Row row : sheet) {
                for (Cell cell : row) {
                    if (cell.getCellType() == org.apache.poi.ss.usermodel.CellType.STRING) {
                        String text = cell.getStringCellValue();

                        // Si la celda es exactamente un placeholder numérico conocido, setear como
                        // número
                        if (isNumericPlaceholder(text)) {
                            String value = placeholders.get(text);
                            if (value != null) {
                                if ("{{DETAIL_1_QTY}}".equals(text)) {
                                    try {
                                        cell.setCellValue(Integer.parseInt(value));
                                        cell.setCellStyle(integerStyle);
                                        continue;
                                    } catch (NumberFormatException ignore) {
                                        // fallback a texto
                                    }
                                } else {
                                    try {
                                        cell.setCellValue(parseDecimal(value));
                                        cell.setCellStyle(decimalStyle);
                                        continue;
                                    } catch (NumberFormatException ignore) {
                                        // fallback a texto
                                    }
                                }
                            }
                        }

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
        final String CONSEC = "{{DETAIL_CONSECUTIVO}}";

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

            // Estilos centrados y con bordes para detalles
            org.apache.poi.ss.usermodel.CellStyle textCenteredStyle = createCenteredBorderedTextStyle(workbook);
            org.apache.poi.ss.usermodel.CellStyle integerCenteredStyle = createCenteredBorderedIntegerStyle(workbook);
            org.apache.poi.ss.usermodel.CellStyle decimalCenteredStyle = createCenteredBorderedDecimalStyle(workbook);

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

                    // Si la celda es numérica, escribir como número con estilo
                    if (base.contains(CONSEC)) {
                        cell.setCellValue(i + 1);
                        cell.setCellStyle(integerCenteredStyle);
                    } else if (base.contains(QTY)) {
                        cell.setCellValue(d.getQuantity());
                        cell.setCellStyle(integerCenteredStyle);
                    } else if (base.contains(PRICE)) {
                        if (d.getUnitPrice() != null) {
                            cell.setCellValue(d.getUnitPrice().doubleValue());
                            cell.setCellStyle(decimalCenteredStyle);
                        } else {
                            cell.setBlank();
                        }
                    } else if (base.contains(TOTAL)) {
                        BigDecimal total = d.total();
                        if (total != null) {
                            cell.setCellValue(total.doubleValue());
                            cell.setCellStyle(decimalCenteredStyle);
                        } else {
                            cell.setBlank();
                        }
                    } else {
                        String replaced = base;
                        replaced = replaced.replace(NAME, safe(d.getProductName()));
                        replaced = replaced.replace(UNIT, safe(d.getUnit()));
                        cell.setCellValue(replaced);
                        cell.setCellStyle(textCenteredStyle);
                    }
                }

                // Unificar el nombre del producto entre columnas D (3) y I (8)
                // Evitar duplicar el merged region de la fila plantilla (i == 0)
                if (i > 0) {
                    try {
                        sheet.addMergedRegion(new CellRangeAddress(targetRowIndex, targetRowIndex, 3, 8));
                    } catch (IllegalArgumentException ignored) {
                        // ya existe o rango inválido; continuar
                    }
                }
            }
        }
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }

    private String formatDecimal(BigDecimal value) {
        if (value == null) {
            return null;
        }
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setDecimalSeparator(',');
        symbols.setGroupingSeparator('.'); // no se usa agrupación
        DecimalFormat df = new DecimalFormat("0.00", symbols);
        df.setGroupingUsed(false);
        return df.format(value);
    }

    private boolean isNumericPlaceholder(String key) {
        return "{{ORDER_TOTAL}}".equals(key)
                || "{{DETAIL_1_QTY}}".equals(key)
                || "{{DETAIL_1_UNIT_PRICE}}".equals(key)
                || "{{DETAIL_1_TOTAL}}".equals(key);
    }

    private double parseDecimal(String value) {
        if (value == null) {
            throw new NumberFormatException("null");
        }
        // aceptar coma o punto como separador decimal, quitar separadores de miles
        String normalized = value.trim().replace(" ", "");
        // Si viene con formato europeo: 1.234,56 -> quitar puntos y cambiar coma por
        // punto
        normalized = normalized.replace(".", "").replace(",", ".");
        return Double.parseDouble(normalized);
    }

    private org.apache.poi.ss.usermodel.CellStyle createDecimalStyle(Workbook workbook) {
        org.apache.poi.ss.usermodel.CellStyle style = workbook.createCellStyle();
        org.apache.poi.ss.usermodel.DataFormat df = workbook.createDataFormat();
        style.setDataFormat(df.getFormat("#,##0.00"));
        return style;
    }

    private org.apache.poi.ss.usermodel.CellStyle createIntegerStyle(Workbook workbook) {
        org.apache.poi.ss.usermodel.CellStyle style = workbook.createCellStyle();
        org.apache.poi.ss.usermodel.DataFormat df = workbook.createDataFormat();
        style.setDataFormat(df.getFormat("#,##0"));
        return style;
    }

    private org.apache.poi.ss.usermodel.CellStyle createCenteredBorderedTextStyle(Workbook workbook) {
        org.apache.poi.ss.usermodel.CellStyle style = workbook.createCellStyle();
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        return style;
    }

    private org.apache.poi.ss.usermodel.CellStyle createCenteredBorderedIntegerStyle(Workbook workbook) {
        org.apache.poi.ss.usermodel.CellStyle style = createIntegerStyle(workbook);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        return style;
    }

    private org.apache.poi.ss.usermodel.CellStyle createCenteredBorderedDecimalStyle(Workbook workbook) {
        org.apache.poi.ss.usermodel.CellStyle style = createDecimalStyle(workbook);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        return style;
    }
}
