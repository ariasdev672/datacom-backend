package co.com.datacom.infrastructure.entryPoints.api.ordencompra;

import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.domain.models.ordencompra.Condiciones;
import co.com.datacom.domain.models.ordencompra.OrdenCompra;
import co.com.datacom.domain.models.ordencompra.OrdenItem;
import co.com.datacom.domain.models.ordencompra.enums.OrdenStatus;
import co.com.datacom.domain.usecase.ordencompra.OrdenCompraUseCase;
import co.com.datacom.infrastructure.entryPoints.api.ordencompra.dto.CreateOrdenCompraDto;
import co.com.datacom.infrastructure.entryPoints.api.ordencompra.dto.OrdenCompraDtoMapper;
import co.com.datacom.infrastructure.entryPoints.api.ordencompra.dto.OrdenCompraResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/ordenes-compra")
@RequiredArgsConstructor
public class OrdenCompraController {

    private final OrdenCompraUseCase useCase;

    @PostMapping
    public ResponseEntity<OrdenCompraResponseDto> create(@Valid @RequestBody CreateOrdenCompraDto dto) {
        OrdenCompra domain = OrdenCompraDtoMapper.toDomain(dto);
        OrdenCompra created = useCase.create(domain);
        return ResponseEntity.status(HttpStatus.CREATED).body(OrdenCompraDtoMapper.toDto(created));
    }

    @GetMapping
    public ResponseEntity<List<OrdenCompraResponseDto>> getAll(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String proveedorId) {
        List<OrdenCompra> list = useCase.getAllFiltered(status, proveedorId);
        List<OrdenCompraResponseDto> dtos = list.stream()
                .map(OrdenCompraDtoMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrdenCompraResponseDto> getById(@PathVariable String id) {
        OrdenCompra found = useCase.getById(id);
        return ResponseEntity.ok(OrdenCompraDtoMapper.toDto(found));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<OrdenCompraResponseDto> update(
            @PathVariable String id,
            @RequestBody CreateOrdenCompraDto dto) {
        OrdenCompra domain = OrdenCompraDtoMapper.toDomain(dto);
        OrdenCompra updated = useCase.update(id, domain);
        return ResponseEntity.ok(OrdenCompraDtoMapper.toDto(updated));
    }

    @PatchMapping("/{id}/items")
    public ResponseEntity<OrdenCompraResponseDto> updateItems(
            @PathVariable String id,
            @Valid @RequestBody List<CreateOrdenCompraDto.OrdenItemDto> itemDtos) {
        List<OrdenItem> items = itemDtos.stream().map(dto -> OrdenItem.builder()
                .descripcion(dto.getDescripcion())
                .unidad(dto.getUnidad())
                .cantidad(dto.getCantidad())
                .valorUnitario(dto.getValorUnitario())
                .build()).collect(Collectors.toList());
        OrdenCompra updated = useCase.updateItems(id, items);
        return ResponseEntity.ok(OrdenCompraDtoMapper.toDto(updated));
    }

    @PatchMapping("/{id}/condiciones")
    public ResponseEntity<OrdenCompraResponseDto> updateCondiciones(
            @PathVariable String id,
            @Valid @RequestBody CreateOrdenCompraDto.CondicionesDto condDto) {
        Condiciones condiciones = Condiciones.builder()
                .formaPago(condDto.getFormaPago())
                .plazoPago(condDto.getPlazoPago())
                .garantias(condDto.getGarantias())
                .lugarEntrega(condDto.getLugarEntrega())
                .fechaEntrega(condDto.getFechaEntrega())
                .observaciones(condDto.getObservaciones())
                .responsableRecepcion(condDto.getResponsableRecepcion())
                .build();
        OrdenCompra updated = useCase.updateCondiciones(id, condiciones);
        return ResponseEntity.ok(OrdenCompraDtoMapper.toDto(updated));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<OrdenCompraResponseDto> updateStatus(
            @PathVariable String id,
            @RequestParam OrdenStatus status) {
        OrdenCompra updated = useCase.updateStatus(id, status);
        return ResponseEntity.ok(OrdenCompraDtoMapper.toDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        useCase.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ==================== PDF Generation ====================
    @GetMapping("/{id}/pdf")
    public ResponseEntity<byte[]> generatePdf(@PathVariable String id) {
        OrdenCompra orden = useCase.getById(id);
        try {
            byte[] pdfBytes = generateOrdenPdf(orden);
            String filename = (orden.getConsecutivo() != null ? orden.getConsecutivo() : orden.getNumero()) + ".pdf";
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=" + filename)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdfBytes);
        } catch (Exception e) {
            throw new RuntimeException("Error al generar PDF: " + e.getMessage(), e);
        }
    }

    // ==================== Excel Generation ====================
    @GetMapping("/{id}/excel")
    public ResponseEntity<byte[]> generateExcel(@PathVariable String id) {
        OrdenCompra orden = useCase.getById(id);
        try {
            byte[] excelBytes = generateOrdenExcel(orden);
            String filename = (orden.getConsecutivo() != null ? orden.getConsecutivo() : orden.getNumero()) + ".xlsx";
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename)
                    .contentType(MediaType
                            .parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                    .body(excelBytes);
        } catch (Exception e) {
            throw new RuntimeException("Error al generar Excel: " + e.getMessage(), e);
        }
    }

    // ==================== PDF Helper (plain text-based PDF) ====================
    private byte[] generateOrdenPdf(OrdenCompra orden) throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        // Simple PDF using basic PDF spec (no iText dependency required)
        // This generates a valid but minimal PDF
        StringBuilder content = new StringBuilder();
        content.append("ORDEN DE COMPRA / SERVICIO\n\n");
        content.append("Consecutivo: ").append(safe(orden.getConsecutivo())).append("\n");
        content.append("Fecha: ").append(orden.getFecha() != null ? orden.getFecha().toString() : "").append("\n");
        content.append("Estado: ").append(safe(String.valueOf(orden.getStatus()))).append("\n\n");

        content.append("DATOS GENERALES\n");
        content.append("Descripción: ").append(safe(orden.getDescripcionCompra())).append("\n");
        content.append("Área Solicitante: ").append(safe(orden.getAreaSolicitante())).append("\n");
        content.append("Comprador: ").append(safe(orden.getComprador())).append("\n\n");

        if (orden.getProveedor() != null) {
            content.append("PROVEEDOR\n");
            content.append("Nombre: ").append(safe(orden.getProveedor().getNombreRazonSocial())).append("\n");
            content.append("NIT: ").append(safe(orden.getProveedor().getNit())).append("\n");
            content.append("Teléfono: ").append(safe(orden.getProveedor().getTelefono())).append("\n");
            content.append("Correo: ").append(safe(orden.getProveedor().getCorreo())).append("\n\n");
        }

        if (orden.getItems() != null) {
            content.append("ITEMS\n");
            content.append(String.format("%-4s %-8s %-6s %-30s %-15s %-15s\n", "N°", "Cantidad", "Unidad",
                    "Descripción", "V. Unitario", "V. Total"));
            content.append("-".repeat(98)).append("\n");
            for (OrdenItem item : orden.getItems()) {
                content.append(String.format("%-4d %-8d %-6s %-30s %-15s %-15s\n",
                        item.getNumeroItem(), item.getCantidad(), safe(item.getUnidad()),
                        truncate(safe(item.getDescripcion()), 30),
                        formatMoney(item.getValorUnitario()), formatMoney(item.getValorTotal())));
            }
            content.append("\n");
        }

        content.append("RESUMEN FINANCIERO\n");
        content.append("Subtotal: ").append(formatMoney(orden.getSubtotal())).append("\n");
        content.append("IVA (").append(orden.getPorcentajeIva()).append("%): ").append(formatMoney(orden.getIva()))
                .append("\n");
        content.append("TOTAL: ").append(formatMoney(orden.getTotalOrden())).append("\n\n");

        if (orden.getCondiciones() != null) {
            content.append("CONDICIONES COMERCIALES\n");
            content.append("Forma de Pago: ").append(safe(String.valueOf(orden.getCondiciones().getFormaPago())))
                    .append("\n");
            if (orden.getCondiciones().getPlazoPago() != null && orden.getCondiciones().getPlazoPago() > 0) {
                content.append("Plazo: ").append(orden.getCondiciones().getPlazoPago()).append(" días\n");
            }
            content.append("Lugar Entrega: ").append(safe(orden.getCondiciones().getLugarEntrega())).append("\n");
        }

        if (orden.getAprobaciones() != null) {
            content.append("\nAPROBACIONES\n");
            content.append("Elaborado por: ").append(safe(orden.getAprobaciones().getElaboradoPor())).append("\n");
            content.append("Aprobado por: ").append(safe(orden.getAprobaciones().getAprobadoPor())).append("\n");
        }

        // Generate simple text-based PDF
        String text = content.toString();
        String pdfContent = generateSimplePdf(text);
        return pdfContent.getBytes("ISO-8859-1");
    }

    private String generateSimplePdf(String text) {
        // Minimal valid PDF with text content
        StringBuilder pdf = new StringBuilder();
        String[] lines = text.split("\n");

        // Build content stream
        StringBuilder stream = new StringBuilder();
        stream.append("BT\n/F1 10 Tf\n");
        int y = 780;
        for (String line : lines) {
            if (y < 50)
                break;
            String escaped = line.replace("\\", "\\\\").replace("(", "\\(").replace(")", "\\)");
            stream.append(String.format("1 0 0 1 50 %d Tm\n(%s) Tj\n", y, escaped));
            y -= 14;
        }
        stream.append("ET\n");
        String streamContent = stream.toString();

        pdf.append("%PDF-1.4\n");

        // Obj 1: Catalog
        pdf.append("1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n");
        // Obj 2: Pages
        pdf.append("2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n");
        // Obj 3: Page
        pdf.append("3 0 obj\n<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] " +
                "/Contents 4 0 R /Resources << /Font << /F1 5 0 R >> >> >>\nendobj\n");
        // Obj 4: Content stream
        pdf.append("4 0 obj\n<< /Length ").append(streamContent.length()).append(" >>\nstream\n");
        pdf.append(streamContent);
        pdf.append("endstream\nendobj\n");
        // Obj 5: Font
        pdf.append("5 0 obj\n<< /Type /Font /Subtype /Type1 /BaseFont /Courier >>\nendobj\n");

        // xref and trailer
        pdf.append("xref\n0 6\n");
        pdf.append("0000000000 65535 f \n");
        pdf.append("0000000009 00000 n \n");
        pdf.append("0000000058 00000 n \n");
        pdf.append("0000000115 00000 n \n");
        pdf.append("0000000266 00000 n \n");
        pdf.append(String.format("0000%06d 00000 n \n", 266 + streamContent.length() + 50));
        pdf.append("trailer\n<< /Size 6 /Root 1 0 R >>\nstartxref\n");
        pdf.append(String.format("%d", 266 + streamContent.length() + 120));
        pdf.append("\n%%EOF\n");

        return pdf.toString();
    }

    // ==================== Excel Helper ====================
    private byte[] generateOrdenExcel(OrdenCompra orden) throws Exception {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Orden de Compra");

            // Styles
            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerFont.setFontHeightInPoints((short) 12);
            headerStyle.setFont(headerFont);

            CellStyle titleStyle = workbook.createCellStyle();
            Font titleFont = workbook.createFont();
            titleFont.setBold(true);
            titleFont.setFontHeightInPoints((short) 14);
            titleStyle.setFont(titleFont);

            CellStyle moneyStyle = workbook.createCellStyle();
            DataFormat format = workbook.createDataFormat();
            moneyStyle.setDataFormat(format.getFormat("#,##0.00"));

            int rowIdx = 0;

            // Title
            Row titleRow = sheet.createRow(rowIdx++);
            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("ORDEN DE COMPRA / SERVICIO");
            titleCell.setCellStyle(titleStyle);

            rowIdx++; // blank row

            // General info
            createLabelValueRow(sheet, rowIdx++, "Consecutivo", safe(orden.getConsecutivo()), headerStyle);
            createLabelValueRow(sheet, rowIdx++, "Fecha", orden.getFecha() != null ? orden.getFecha().toString() : "",
                    headerStyle);
            createLabelValueRow(sheet, rowIdx++, "Estado", safe(String.valueOf(orden.getStatus())), headerStyle);
            createLabelValueRow(sheet, rowIdx++, "Descripción", safe(orden.getDescripcionCompra()), headerStyle);
            createLabelValueRow(sheet, rowIdx++, "Área Solicitante", safe(orden.getAreaSolicitante()), headerStyle);
            createLabelValueRow(sheet, rowIdx++, "Comprador", safe(orden.getComprador()), headerStyle);

            rowIdx++; // blank

            // Proveedor
            if (orden.getProveedor() != null) {
                Row provHeader = sheet.createRow(rowIdx++);
                provHeader.createCell(0).setCellValue("PROVEEDOR");
                provHeader.getCell(0).setCellStyle(headerStyle);
                createLabelValueRow(sheet, rowIdx++, "Nombre", safe(orden.getProveedor().getNombreRazonSocial()), null);
                createLabelValueRow(sheet, rowIdx++, "NIT", safe(orden.getProveedor().getNit()), null);
                createLabelValueRow(sheet, rowIdx++, "Teléfono", safe(orden.getProveedor().getTelefono()), null);
                createLabelValueRow(sheet, rowIdx++, "Correo", safe(orden.getProveedor().getCorreo()), null);
                rowIdx++;
            }

            // Items header
            Row itemHeaderRow = sheet.createRow(rowIdx++);
            String[] headers = { "N°", "Cantidad", "Unidad", "Descripción", "Valor Unitario", "Valor Total" };
            for (int i = 0; i < headers.length; i++) {
                Cell cell = itemHeaderRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }

            // Items data
            if (orden.getItems() != null) {
                for (OrdenItem item : orden.getItems()) {
                    Row row = sheet.createRow(rowIdx++);
                    row.createCell(0).setCellValue(item.getNumeroItem());
                    row.createCell(1).setCellValue(item.getCantidad());
                    row.createCell(2).setCellValue(safe(item.getUnidad()));
                    row.createCell(3).setCellValue(safe(item.getDescripcion()));
                    if (item.getValorUnitario() != null) {
                        Cell vuCell = row.createCell(4);
                        vuCell.setCellValue(item.getValorUnitario().doubleValue());
                        vuCell.setCellStyle(moneyStyle);
                    }
                    if (item.getValorTotal() != null) {
                        Cell vtCell = row.createCell(5);
                        vtCell.setCellValue(item.getValorTotal().doubleValue());
                        vtCell.setCellStyle(moneyStyle);
                    }
                }
            }

            rowIdx++; // blank
            createLabelValueRow(sheet, rowIdx++, "Subtotal", formatMoney(orden.getSubtotal()), headerStyle);
            createLabelValueRow(sheet, rowIdx++, "IVA (" + orden.getPorcentajeIva() + "%)", formatMoney(orden.getIva()),
                    headerStyle);
            createLabelValueRow(sheet, rowIdx++, "TOTAL ORDEN", formatMoney(orden.getTotalOrden()), headerStyle);

            // Condiciones
            if (orden.getCondiciones() != null) {
                rowIdx++;
                Row condHeader = sheet.createRow(rowIdx++);
                condHeader.createCell(0).setCellValue("CONDICIONES COMERCIALES");
                condHeader.getCell(0).setCellStyle(headerStyle);
                createLabelValueRow(sheet, rowIdx++, "Forma de Pago",
                        safe(String.valueOf(orden.getCondiciones().getFormaPago())), null);
                if (orden.getCondiciones().getPlazoPago() != null && orden.getCondiciones().getPlazoPago() > 0) {
                    createLabelValueRow(sheet, rowIdx++, "Plazo (días)",
                            String.valueOf(orden.getCondiciones().getPlazoPago()), null);
                }
                createLabelValueRow(sheet, rowIdx++, "Lugar Entrega", safe(orden.getCondiciones().getLugarEntrega()),
                        null);
            }

            // Aprobaciones
            if (orden.getAprobaciones() != null) {
                rowIdx++;
                Row aprobHeader = sheet.createRow(rowIdx++);
                aprobHeader.createCell(0).setCellValue("APROBACIONES");
                aprobHeader.getCell(0).setCellStyle(headerStyle);
                createLabelValueRow(sheet, rowIdx++, "Elaborado por", safe(orden.getAprobaciones().getElaboradoPor()),
                        null);
                createLabelValueRow(sheet, rowIdx++, "Aprobado por", safe(orden.getAprobaciones().getAprobadoPor()),
                        null);
            }

            // Auto-size columns
            for (int i = 0; i < 6; i++) {
                sheet.autoSizeColumn(i);
            }

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            workbook.write(baos);
            return baos.toByteArray();
        }
    }

    private void createLabelValueRow(Sheet sheet, int rowIdx, String label, String value, CellStyle labelStyle) {
        Row row = sheet.createRow(rowIdx);
        Cell labelCell = row.createCell(0);
        labelCell.setCellValue(label);
        if (labelStyle != null)
            labelCell.setCellStyle(labelStyle);
        row.createCell(1).setCellValue(value != null ? value : "");
    }

    private String safe(String val) {
        return val != null ? val : "";
    }

    private String truncate(String val, int max) {
        if (val == null)
            return "";
        return val.length() > max ? val.substring(0, max - 3) + "..." : val;
    }

    private String formatMoney(BigDecimal val) {
        if (val == null)
            return "$0.00";
        return String.format("$%,.2f", val.doubleValue());
    }

    // ==================== Error Handlers ====================
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, Object> errorBody = new HashMap<>();
        Map<String, Object> innerError = new HashMap<>();
        innerError.put("code", "VALIDATION_FAILED");
        innerError.put("message", "Existen errores de validación en la petición");
        List<Map<String, String>> fieldErrors = ex.getBindingResult().getAllErrors().stream().map(error -> {
            Map<String, String> fieldError = new HashMap<>();
            fieldError.put("field", ((FieldError) error).getField());
            fieldError.put("message", error.getDefaultMessage());
            return fieldError;
        }).collect(Collectors.toList());
        innerError.put("fieldErrors", fieldErrors);
        errorBody.put("error", innerError);
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(errorBody);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgument(IllegalArgumentException ex) {
        Map<String, Object> errorBody = new HashMap<>();
        Map<String, Object> innerError = new HashMap<>();
        boolean isConflict = ex.getMessage().contains("ya existe");
        HttpStatus status = isConflict ? HttpStatus.CONFLICT : HttpStatus.NOT_FOUND;
        innerError.put("code", isConflict ? "CONFLICT" : "NOT_FOUND");
        innerError.put("message", ex.getMessage());
        errorBody.put("error", innerError);
        return ResponseEntity.status(status).body(errorBody);
    }
}
