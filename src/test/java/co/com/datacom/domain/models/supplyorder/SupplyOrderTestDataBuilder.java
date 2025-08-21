package co.com.datacom.domain.models.supplyorder;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;

/**
 * Test Data Builder para crear objetos de prueba reutilizables para SupplyOrder
 * y clases relacionadas.
 * Sigue el patrón Builder para tests mantenibles y legibles.
 */
public class SupplyOrderTestDataBuilder {

    // ================ SupplyOrder Builders ================

    /**
     * Crea un SupplyOrder básico válido para pruebas
     */
    public static SupplyOrder createValidSupplyOrder() {
        return SupplyOrder.builder()
                .id("SO-001")
                .code("SO-2024-001")
                .description("Test Supply Order")
                .subdireccion("Test Department")
                .approvalLevel(ApprovalLevel.CUANTIA_SIMPLE_GENERAL)
                .warranty("12 meses")
                .ownerUserId("test-owner")
                .notes("Test notes")
                .shippingAddress(createDefaultShippingAddress())
                .details(java.util.Arrays.asList(createDefaultDetail()))
                .approvers(java.util.Arrays.asList(
                        createDefaultLeaderApprover(),
                        createDefaultSubdirectorApprover()))
                .planItems(java.util.Arrays.asList(createDefaultPlanItem()))
                .build();
    }

    /**
     * Crea un SupplyOrder con campos requeridos mínimos
     */
    public static SupplyOrder createMinimalSupplyOrder() {
        return SupplyOrder.builder()
                .id("SO-MINIMAL")
                .description("Minimal order")
                .approvalLevel(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA)
                .ownerUserId("minimal-owner")
                .build();
    }

    /**
     * Crea un SupplyOrder para nivel MINIMA_CUANTIA
     */
    public static SupplyOrder createMinimaCuantiaSupplyOrder() {
        return SupplyOrder.builder()
                .id("SO-MINIMA")
                .code("SO-2024-MINIMA")
                .description("High value supply order")
                .subdireccion("Finance Department")
                .approvalLevel(ApprovalLevel.MINIMA_CUANTIA)
                .warranty("24 meses")
                .ownerUserId("finance-owner")
                .notes("High value procurement")
                .shippingAddress(createDefaultShippingAddress())
                .details(java.util.Arrays.asList(
                        createDetail("1", "Server Equipment", 1, "unidad", new BigDecimal("8000000"))))
                .approvers(java.util.Arrays.asList(
                        createApprover("1", "sub1", "subdirector@test.com", "SUBDIRECTOR_A_CARGO"),
                        createApprover("2", "admin1", "admin@test.com", "SUBDIRECTOR_ADMINISTRATIVO")))
                .planItems(java.util.Arrays.asList(createDefaultPlanItem()))
                .build();
    }

    /**
     * Builder fluido para SupplyOrder personalizable
     */
    public static SupplyOrderBuilder aSupplyOrder() {
        return new SupplyOrderBuilder();
    }

    public static class SupplyOrderBuilder {
        private String id = "SO-BUILDER";
        private String code = "SO-2024-BUILDER";
        private String description = "Builder Supply Order";
        private String subdireccion = "Builder Department";
        private ApprovalLevel approvalLevel = ApprovalLevel.CUANTIA_SIMPLE_GENERAL;
        private String warranty = "12 meses";
        private String ownerUserId = "builder-owner";
        private String notes = "Builder notes";
        private ShippingAddress shippingAddress = createDefaultShippingAddress();
        private java.util.List<SupplyOrderDetail> details = java.util.Arrays.asList(createDefaultDetail());
        private java.util.List<SupplyOrderApprover> approvers = java.util.Arrays.asList(createDefaultLeaderApprover(),
                createDefaultSubdirectorApprover());
        private java.util.List<SupplyOrderPlanItem> planItems = java.util.Arrays.asList(createDefaultPlanItem());

        public SupplyOrderBuilder withId(String id) {
            this.id = id;
            return this;
        }

        public SupplyOrderBuilder withCode(String code) {
            this.code = code;
            return this;
        }

        public SupplyOrderBuilder withDescription(String description) {
            this.description = description;
            return this;
        }

        public SupplyOrderBuilder withSubdireccion(String subdireccion) {
            this.subdireccion = subdireccion;
            return this;
        }

        public SupplyOrderBuilder withApprovalLevel(ApprovalLevel approvalLevel) {
            this.approvalLevel = approvalLevel;
            return this;
        }

        public SupplyOrderBuilder withWarranty(String warranty) {
            this.warranty = warranty;
            return this;
        }

        public SupplyOrderBuilder withOwnerUserId(String ownerUserId) {
            this.ownerUserId = ownerUserId;
            return this;
        }

        public SupplyOrderBuilder withNotes(String notes) {
            this.notes = notes;
            return this;
        }

        public SupplyOrderBuilder withShippingAddress(ShippingAddress shippingAddress) {
            this.shippingAddress = shippingAddress;
            return this;
        }

        public SupplyOrderBuilder withDetails(java.util.List<SupplyOrderDetail> details) {
            this.details = details;
            return this;
        }

        public SupplyOrderBuilder withApprovers(java.util.List<SupplyOrderApprover> approvers) {
            this.approvers = approvers;
            return this;
        }

        public SupplyOrderBuilder withPlanItems(java.util.List<SupplyOrderPlanItem> planItems) {
            this.planItems = planItems;
            return this;
        }

        public SupplyOrder build() {
            return SupplyOrder.builder()
                    .id(id)
                    .code(code)
                    .description(description)
                    .subdireccion(subdireccion)
                    .approvalLevel(approvalLevel)
                    .warranty(warranty)
                    .ownerUserId(ownerUserId)
                    .notes(notes)
                    .shippingAddress(shippingAddress)
                    .details(details)
                    .approvers(approvers)
                    .planItems(planItems)
                    .build();
        }
    }

    // ================ SupplyOrderDetail Builders ================

    /**
     * Crea un SupplyOrderDetail básico
     */
    public static SupplyOrderDetail createDefaultDetail() {
        return createDetail("1", "Laptop", 1, "unidad", new BigDecimal("2500000"));
    }

    /**
     * Crea un SupplyOrderDetail personalizado
     */
    public static SupplyOrderDetail createDetail(String id, String productName, int quantity, String unit,
            BigDecimal unitPrice) {
        return SupplyOrderDetail.builder()
                .id(id)
                .productName(productName)
                .quantity(quantity)
                .unit(unit)
                .unitPrice(unitPrice)
                .build();
    }

    /**
     * Crea detalles para orden de bajo valor
     */
    public static java.util.List<SupplyOrderDetail> createLowValueDetails() {
        return java.util.Arrays.asList(
                createDetail("1", "Mouse", 10, "unidad", new BigDecimal("50000")),
                createDetail("2", "Keyboard", 10, "unidad", new BigDecimal("100000")));
    }

    /**
     * Crea detalles para orden de alto valor
     */
    public static java.util.List<SupplyOrderDetail> createHighValueDetails() {
        return java.util.Arrays.asList(
                createDetail("1", "Server", 2, "unidad", new BigDecimal("5000000")),
                createDetail("2", "Storage Array", 1, "unidad", new BigDecimal("3000000")));
    }

    // ================ SupplyOrderApprover Builders ================

    /**
     * Crea un aprobador LIDER por defecto
     */
    public static SupplyOrderApprover createDefaultLeaderApprover() {
        return createApprover("1", "leader123", "leader@test.com", "LIDER");
    }

    /**
     * Crea un aprobador SUBDIRECTOR_A_CARGO por defecto
     */
    public static SupplyOrderApprover createDefaultSubdirectorApprover() {
        return createApprover("2", "subdirector123", "subdirector@test.com", "SUBDIRECTOR_A_CARGO");
    }

    /**
     * Crea un aprobador SUBDIRECTOR_ADMINISTRATIVO
     */
    public static SupplyOrderApprover createAdministrativeSubdirectorApprover() {
        return createApprover("3", "admin123", "admin@test.com", "SUBDIRECTOR_ADMINISTRATIVO");
    }

    /**
     * Crea un SupplyOrderApprover personalizado
     */
    public static SupplyOrderApprover createApprover(String id, String userId, String email, String userPosition) {
        return SupplyOrderApprover.builder()
                .id(id)
                .userId(userId)
                .email(email)
                .userPosition(userPosition)
                .approved(false)
                .approvalDate(null)
                .rejectionReason(null)
                .build();
    }

    /**
     * Crea un aprobador que ya aprobó
     */
    public static SupplyOrderApprover createApprovedApprover(String id, String userId, String email,
            String userPosition) {
        return SupplyOrderApprover.builder()
                .id(id)
                .userId(userId)
                .email(email)
                .userPosition(userPosition)
                .approved(true)
                .approvalDate(new Date())
                .rejectionReason(null)
                .build();
    }

    /**
     * Crea un aprobador que rechazó
     */
    public static SupplyOrderApprover createRejectedApprover(String id, String userId, String email,
            String userPosition, String rejectionReason) {
        return SupplyOrderApprover.builder()
                .id(id)
                .userId(userId)
                .email(email)
                .userPosition(userPosition)
                .approved(false)
                .approvalDate(new Date())
                .rejectionReason(rejectionReason)
                .build();
    }

    /**
     * Crea lista de aprobadores para CUANTIA_SIMPLE_LOGISTICA
     */
    public static java.util.List<SupplyOrderApprover> createCuantiaSimpleLogisticaApprovers() {
        return java.util.Arrays.asList(
                createApprover("1", "leader1", "leader1@test.com", "LIDER"),
                createApprover("2", "leader2", "leader2@test.com", "LIDER"));
    }

    /**
     * Crea lista de aprobadores para CUANTIA_SIMPLE_GENERAL
     */
    public static java.util.List<SupplyOrderApprover> createCuantiaSimpleGeneralApprovers() {
        return java.util.Arrays.asList(
                createDefaultLeaderApprover(),
                createDefaultSubdirectorApprover());
    }

    /**
     * Crea lista de aprobadores para MINIMA_CUANTIA
     */
    public static java.util.List<SupplyOrderApprover> createMinimaCuantiaApprovers() {
        return java.util.Arrays.asList(
                createDefaultSubdirectorApprover(),
                createAdministrativeSubdirectorApprover());
    }

    // ================ SupplyOrderPlanItem Builders ================

    /**
     * Crea un SupplyOrderPlanItem por defecto
     */
    public static SupplyOrderPlanItem createDefaultPlanItem() {
        return createPlanItem("1", "PLAN-ITEM-001", 100.0, new BigDecimal("2500000"), "Plan General_Item Principal");
    }

    /**
     * Crea un SupplyOrderPlanItem personalizado con descripción
     */
    public static SupplyOrderPlanItem createPlanItem(String id, String planItemId, double percentage,
            BigDecimal allocatedAmount, String description) {
        return SupplyOrderPlanItem.builder()
                .id(id)
                .planItemId(planItemId)
                .percentage(percentage)
                .allocatedAmount(allocatedAmount)
                .planItemDescription(description)
                .build();
    }

    /**
     * Crea un SupplyOrderPlanItem personalizado sin descripción (para backward
     * compatibility)
     */
    public static SupplyOrderPlanItem createPlanItem(String id, String planItemId, double percentage,
            BigDecimal allocatedAmount) {
        return createPlanItem(id, planItemId, percentage, allocatedAmount, "Plan Test_Item Test");
    }

    /**
     * Crea múltiples plan items con porcentajes que suman 100%
     */
    public static java.util.List<SupplyOrderPlanItem> createMultiplePlanItemsValid() {
        return java.util.Arrays.asList(
                createPlanItem("1", "PLAN-ITEM-001", 60.0, new BigDecimal("1500000"), "Plan A_Item Equipos"),
                createPlanItem("2", "PLAN-ITEM-002", 40.0, new BigDecimal("1000000"), "Plan B_Item Software"));
    }

    /**
     * Crea múltiples plan items con porcentajes que NO suman 100%
     */
    public static java.util.List<SupplyOrderPlanItem> createMultiplePlanItemsInvalid() {
        return java.util.Arrays.asList(
                createPlanItem("1", "PLAN-ITEM-001", 60.0, new BigDecimal("1500000"), "Plan A_Item Equipos"),
                createPlanItem("2", "PLAN-ITEM-002", 30.0, new BigDecimal("750000"), "Plan B_Item Software") // Solo
                                                                                                             // suma 90%
        );
    }

    // ================ ShippingAddress Builders ================

    /**
     * Crea un ShippingAddress por defecto
     */
    public static ShippingAddress createDefaultShippingAddress() {
        return createShippingAddress("Cra 7 #26-20", "Juan Perez", "3001234567");
    }

    /**
     * Crea un ShippingAddress personalizado
     */
    public static ShippingAddress createShippingAddress(String address, String contact, String cellphone) {
        Calendar deliveryDate = Calendar.getInstance();
        deliveryDate.add(Calendar.DAY_OF_MONTH, 30); // 30 días desde hoy

        return ShippingAddress.builder()
                .address(address)
                .contact(contact)
                .cellphone(cellphone)
                .deliveryDate(deliveryDate)
                .build();
    }

    /**
     * Crea un ShippingAddress con fecha específica
     */
    public static ShippingAddress createShippingAddressWithDate(String address, String contact, String cellphone,
            Calendar deliveryDate) {
        return ShippingAddress.builder()
                .address(address)
                .contact(contact)
                .cellphone(cellphone)
                .deliveryDate(deliveryDate)
                .build();
    }

    // ================ Utility Methods ================

    /**
     * Crea una fecha futura para tests
     */
    public static Calendar createFutureDate(int daysFromNow) {
        Calendar date = Calendar.getInstance();
        date.add(Calendar.DAY_OF_MONTH, daysFromNow);
        return date;
    }

    /**
     * Crea una fecha pasada para tests
     */
    public static Calendar createPastDate(int daysAgo) {
        Calendar date = Calendar.getInstance();
        date.add(Calendar.DAY_OF_MONTH, -daysAgo);
        return date;
    }

    /**
     * Crea un SupplyOrder inválido para tests de validación
     */
    public static SupplyOrder createInvalidSupplyOrder() {
        return SupplyOrder.builder()
                .id(null) // Campo requerido faltante
                .description(null) // Campo requerido faltante
                .ownerUserId(null) // Campo requerido faltante
                .approvers(null) // Lista requerida faltante
                .details(null) // Lista requerida faltante
                .planItems(null) // Lista requerida faltante
                .shippingAddress(null) // Objeto requerido faltante
                .build();
    }
}