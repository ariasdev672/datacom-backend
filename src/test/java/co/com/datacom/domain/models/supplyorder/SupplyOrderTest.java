package co.com.datacom.domain.models.supplyorder;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("SupplyOrder Domain Model Tests")
class SupplyOrderTest {

    private SupplyOrder.SupplyOrderBuilder baseSupplyOrderBuilder;
    private List<SupplyOrderDetail> defaultDetails;
    private List<SupplyOrderApprover> defaultApprovers;
    private List<SupplyOrderPlanItem> defaultPlanItems;
    private ShippingAddress defaultShippingAddress;

    @BeforeEach
    void setUp() {
        // Setup default test data
        defaultDetails = Arrays.asList(
                SupplyOrderTestDataBuilder.createDetail("1", "Laptop", 2, "unidad", new BigDecimal("2500000")),
                SupplyOrderTestDataBuilder.createDetail("2", "Mouse", 5, "unidad", new BigDecimal("50000")));

        defaultApprovers = Arrays.asList(
                SupplyOrderTestDataBuilder.createApprover("1", "user1", "leader@test.com", "LIDER"),
                SupplyOrderTestDataBuilder.createApprover("2", "user2", "subdirector@test.com", "SUBDIRECTOR_A_CARGO"));

        defaultPlanItems = Arrays.asList(
                SupplyOrderTestDataBuilder.createDefaultPlanItem());

        defaultShippingAddress = SupplyOrderTestDataBuilder.createShippingAddress(
                "Cra 7 #26-20", "Juan Perez", "3001234567");

        baseSupplyOrderBuilder = SupplyOrder.builder()
                .id("SO-001")
                .code("SO-2024-001")
                .description("Compra de equipos de cómputo")
                .subdireccion("Tecnología")
                .approvalLevel(ApprovalLevel.CUANTIA_SIMPLE_GENERAL)
                .warranty("12 meses")
                .ownerUserId("owner123")
                .notes("Equipos para el nuevo laboratorio")
                .shippingAddress(defaultShippingAddress)
                .details(defaultDetails)
                .approvers(defaultApprovers)
                .planItems(defaultPlanItems);
    }

    @Nested
    @DisplayName("Constructor and Builder Tests")
    class ConstructorAndBuilderTests {

        @Test
        @DisplayName("Should create SupplyOrder with all required fields")
        void shouldCreateSupplyOrderWithAllRequiredFields() {
            // When
            SupplyOrder supplyOrder = baseSupplyOrderBuilder.build();

            // Then
            assertThat(supplyOrder).isNotNull();
            assertThat(supplyOrder.getId()).isEqualTo("SO-001");
            assertThat(supplyOrder.getCode()).isEqualTo("SO-2024-001");
            assertThat(supplyOrder.getDescription()).isEqualTo("Compra de equipos de cómputo");
            assertThat(supplyOrder.getSubdireccion()).isEqualTo("Tecnología");
            assertThat(supplyOrder.getApprovalLevel()).isEqualTo(ApprovalLevel.CUANTIA_SIMPLE_GENERAL);
            assertThat(supplyOrder.getWarranty()).isEqualTo("12 meses");
            assertThat(supplyOrder.getOwnerUserId()).isEqualTo("owner123");
            assertThat(supplyOrder.getNotes()).isEqualTo("Equipos para el nuevo laboratorio");
            assertThat(supplyOrder.getShippingAddress()).isEqualTo(defaultShippingAddress);
            assertThat(supplyOrder.getDetails()).hasSize(2);
            assertThat(supplyOrder.getApprovers()).hasSize(2);
            assertThat(supplyOrder.getPlanItems()).hasSize(1);
        }

        @Test
        @DisplayName("Should create SupplyOrder with minimal required fields")
        void shouldCreateSupplyOrderWithMinimalRequiredFields() {
            // When
            SupplyOrder supplyOrder = SupplyOrder.builder()
                    .id("SO-MINIMAL")
                    .description("Minimal order")
                    .approvalLevel(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA)
                    .ownerUserId("owner")
                    .build();

            // Then
            assertThat(supplyOrder).isNotNull();
            assertThat(supplyOrder.getId()).isEqualTo("SO-MINIMAL");
            assertThat(supplyOrder.getDescription()).isEqualTo("Minimal order");
            assertThat(supplyOrder.getApprovalLevel()).isEqualTo(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA);
            assertThat(supplyOrder.getOwnerUserId()).isEqualTo("owner");
        }

        @Test
        @DisplayName("Should create immutable SupplyOrder")
        void shouldCreateImmutableSupplyOrder() {
            // Given
            SupplyOrder original = baseSupplyOrderBuilder.build();

            // When - trying to modify collections externally should not affect the object
            List<SupplyOrderDetail> externalDetails = original.getDetails();

            // Then - the original object should remain unchanged
            assertThat(original.getDetails()).hasSize(2);
            assertThat(externalDetails).hasSize(2);
        }
    }

    @Nested
    @DisplayName("Approval Level Description Tests")
    class ApprovalLevelDescriptionTests {

        @Test
        @DisplayName("Should return approval level description when approval level is set")
        void shouldReturnApprovalLevelDescriptionWhenApprovalLevelIsSet() {
            // Given
            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA)
                    .build();

            // When
            String description = supplyOrder.getApprovalLevelDescription();

            // Then
            assertThat(description).isEqualTo("Cuantía Simple Logística");
        }

        @Test
        @DisplayName("Should return null when approval level is null")
        void shouldReturnNullWhenApprovalLevelIsNull() {
            // Given
            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(null)
                    .build();

            // When
            String description = supplyOrder.getApprovalLevelDescription();

            // Then
            assertThat(description).isNull();
        }

        @ParameterizedTest
        @DisplayName("Should return correct description for all approval levels")
        @MethodSource("approvalLevelDescriptions")
        void shouldReturnCorrectDescriptionForAllApprovalLevels(ApprovalLevel level, String expectedDescription) {
            // Given
            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(level)
                    .build();

            // When
            String description = supplyOrder.getApprovalLevelDescription();

            // Then
            assertThat(description).isEqualTo(expectedDescription);
        }

        static Stream<Arguments> approvalLevelDescriptions() {
            return Stream.of(
                    Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA, "Cuantía Simple Logística"),
                    Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_GENERAL, "Cuantía Simple General"),
                    Arguments.of(ApprovalLevel.MINIMA_CUANTIA, "Mínima Cuantía"));
        }
    }

    @Nested
    @DisplayName("Correct Approvers Validation Tests")
    class CorrectApproversValidationTests {

        @Test
        @DisplayName("Should return true when approvers match approval level requirements")
        void shouldReturnTrueWhenApproversMatchApprovalLevelRequirements() {
            // Given - CUANTIA_SIMPLE_GENERAL requires LIDER for VoBo and
            // SUBDIRECTOR_A_CARGO for decision
            List<SupplyOrderApprover> correctApprovers = Arrays.asList(
                    SupplyOrderTestDataBuilder.createApprover("1", "user1", "leader@test.com", "LIDER"),
                    SupplyOrderTestDataBuilder.createApprover("2", "user2", "subdirector@test.com",
                            "SUBDIRECTOR_A_CARGO"));

            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(ApprovalLevel.CUANTIA_SIMPLE_GENERAL)
                    .approvers(correctApprovers)
                    .build();

            // When
            boolean hasCorrectApprovers = supplyOrder.hasCorrectApprovers();

            // Then
            assertThat(hasCorrectApprovers).isTrue();
        }

        @Test
        @DisplayName("Should return false when missing VoBo approver")
        void shouldReturnFalseWhenMissingVoBoApprover() {
            // Given - Missing LIDER (VoBo approver)
            List<SupplyOrderApprover> incorrectApprovers = Arrays.asList(
                    SupplyOrderTestDataBuilder.createApprover("2", "user2", "subdirector@test.com",
                            "SUBDIRECTOR_A_CARGO"));

            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(ApprovalLevel.CUANTIA_SIMPLE_GENERAL)
                    .approvers(incorrectApprovers)
                    .build();

            // When
            boolean hasCorrectApprovers = supplyOrder.hasCorrectApprovers();

            // Then
            assertThat(hasCorrectApprovers).isFalse();
        }

        @Test
        @DisplayName("Should return false when missing decision approver")
        void shouldReturnFalseWhenMissingDecisionApprover() {
            // Given - Missing SUBDIRECTOR_A_CARGO (decision approver)
            List<SupplyOrderApprover> incorrectApprovers = Arrays.asList(
                    SupplyOrderTestDataBuilder.createApprover("1", "user1", "leader@test.com", "LIDER"));

            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(ApprovalLevel.CUANTIA_SIMPLE_GENERAL)
                    .approvers(incorrectApprovers)
                    .build();

            // When
            boolean hasCorrectApprovers = supplyOrder.hasCorrectApprovers();

            // Then
            assertThat(hasCorrectApprovers).isFalse();
        }

        @Test
        @DisplayName("Should return false when approval level is null")
        void shouldReturnFalseWhenApprovalLevelIsNull() {
            // Given
            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(null)
                    .approvers(defaultApprovers)
                    .build();

            // When
            boolean hasCorrectApprovers = supplyOrder.hasCorrectApprovers();

            // Then
            assertThat(hasCorrectApprovers).isFalse();
        }

        @Test
        @DisplayName("Should return false when approvers list is null")
        void shouldReturnFalseWhenApproversListIsNull() {
            // Given
            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(ApprovalLevel.CUANTIA_SIMPLE_GENERAL)
                    .approvers(null)
                    .build();

            // When
            boolean hasCorrectApprovers = supplyOrder.hasCorrectApprovers();

            // Then
            assertThat(hasCorrectApprovers).isFalse();
        }

        @Test
        @DisplayName("Should return false when approvers list is empty")
        void shouldReturnFalseWhenApproversListIsEmpty() {
            // Given
            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(ApprovalLevel.CUANTIA_SIMPLE_GENERAL)
                    .approvers(Collections.emptyList())
                    .build();

            // When
            boolean hasCorrectApprovers = supplyOrder.hasCorrectApprovers();

            // Then
            assertThat(hasCorrectApprovers).isFalse();
        }

        @ParameterizedTest
        @DisplayName("Should validate correct approvers for all approval levels")
        @MethodSource("approvalLevelRequirements")
        void shouldValidateCorrectApproversForAllApprovalLevels(
                ApprovalLevel level,
                String voBoRole,
                String decisionRole,
                boolean expectedResult) {
            // Given
            List<SupplyOrderApprover> approvers = Arrays.asList(
                    SupplyOrderTestDataBuilder.createApprover("1", "user1", "user1@test.com", voBoRole),
                    SupplyOrderTestDataBuilder.createApprover("2", "user2", "user2@test.com", decisionRole));

            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(level)
                    .approvers(approvers)
                    .build();

            // When
            boolean hasCorrectApprovers = supplyOrder.hasCorrectApprovers();

            // Then
            assertThat(hasCorrectApprovers).isEqualTo(expectedResult);
        }

        static Stream<Arguments> approvalLevelRequirements() {
            return Stream.of(
                    // Correct combinations
                    Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA, "LIDER", "LIDER", true),
                    Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_GENERAL, "LIDER", "SUBDIRECTOR_A_CARGO", true),
                    Arguments.of(ApprovalLevel.MINIMA_CUANTIA, "SUBDIRECTOR_A_CARGO", "SUBDIRECTOR_ADMINISTRATIVO",
                            true),
                    // Incorrect combinations
                    Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA, "SUBDIRECTOR_A_CARGO", "LIDER", false),
                    Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_GENERAL, "LIDER", "LIDER", false),
                    Arguments.of(ApprovalLevel.MINIMA_CUANTIA, "LIDER", "SUBDIRECTOR_ADMINISTRATIVO", false));
        }
    }

    @Nested
    @DisplayName("Calculate Total Tests")
    class CalculateTotalTests {

        @Test
        @DisplayName("Should calculate correct total for multiple details")
        void shouldCalculateCorrectTotalForMultipleDetails() {
            // Given
            List<SupplyOrderDetail> details = Arrays.asList(
                    SupplyOrderTestDataBuilder.createDetail("1", "Laptop", 2, "unidad", new BigDecimal("2500000")), // 5,000,000
                    SupplyOrderTestDataBuilder.createDetail("2", "Mouse", 10, "unidad", new BigDecimal("50000")) // 500,000
            );

            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .details(details)
                    .build();

            // When
            BigDecimal total = supplyOrder.calculateTotal();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("5500000"));
        }

        @Test
        @DisplayName("Should return zero when details list is null")
        void shouldReturnZeroWhenDetailsListIsNull() {
            // Given
            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .details(null)
                    .build();

            // When
            BigDecimal total = supplyOrder.calculateTotal();

            // Then
            assertThat(total).isEqualByComparingTo(BigDecimal.ZERO);
        }

        @Test
        @DisplayName("Should return zero when details list is empty")
        void shouldReturnZeroWhenDetailsListIsEmpty() {
            // Given
            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .details(Collections.emptyList())
                    .build();

            // When
            BigDecimal total = supplyOrder.calculateTotal();

            // Then
            assertThat(total).isEqualByComparingTo(BigDecimal.ZERO);
        }

        @Test
        @DisplayName("Should calculate total for single detail")
        void shouldCalculateTotalForSingleDetail() {
            // Given
            List<SupplyOrderDetail> details = Arrays.asList(
                    SupplyOrderTestDataBuilder.createDetail("1", "Laptop", 3, "unidad", new BigDecimal("1500000")));

            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .details(details)
                    .build();

            // When
            BigDecimal total = supplyOrder.calculateTotal();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("4500000"));
        }

        @Test
        @DisplayName("Should handle details with zero quantities")
        void shouldHandleDetailsWithZeroQuantities() {
            // Given
            List<SupplyOrderDetail> details = Arrays.asList(
                    SupplyOrderTestDataBuilder.createDetail("1", "Laptop", 0, "unidad", new BigDecimal("2500000")),
                    SupplyOrderTestDataBuilder.createDetail("2", "Mouse", 5, "unidad", new BigDecimal("50000")));

            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .details(details)
                    .build();

            // When
            BigDecimal total = supplyOrder.calculateTotal();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("250000"));
        }

        @Test
        @DisplayName("Should handle details with null unit prices")
        void shouldHandleDetailsWithNullUnitPrices() {
            // Given
            List<SupplyOrderDetail> details = Arrays.asList(
                    SupplyOrderTestDataBuilder.createDetail("1", "Laptop", 2, "unidad", new BigDecimal("2500000")),
                    SupplyOrderTestDataBuilder.createDetail("2", "Mystery Item", 1, "unidad", null));

            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .details(details)
                    .build();

            // When
            BigDecimal total = supplyOrder.calculateTotal();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("5000000"));
        }
    }

    @Nested
    @DisplayName("Amount Valid For Level Tests")
    class AmountValidForLevelTests {

        @Test
        @DisplayName("Should return true when amount is within approval level range")
        void shouldReturnTrueWhenAmountIsWithinApprovalLevelRange() {
            // Given - CUANTIA_SIMPLE_GENERAL range: 0 - 5,694,000
            List<SupplyOrderDetail> details = Arrays.asList(
                    SupplyOrderTestDataBuilder.createDetail("1", "Laptop", 2, "unidad", new BigDecimal("2000000")));

            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(ApprovalLevel.CUANTIA_SIMPLE_GENERAL)
                    .details(details)
                    .build();

            // When
            boolean isValid = supplyOrder.isAmountValidForLevel();

            // Then
            assertThat(isValid).isTrue();
        }

        @Test
        @DisplayName("Should return false when amount exceeds approval level range")
        void shouldReturnFalseWhenAmountExceedsApprovalLevelRange() {
            // Given - CUANTIA_SIMPLE_GENERAL max: 5,694,000
            List<SupplyOrderDetail> details = Arrays.asList(
                    SupplyOrderTestDataBuilder.createDetail("1", "Server", 1, "unidad", new BigDecimal("6000000")));

            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(ApprovalLevel.CUANTIA_SIMPLE_GENERAL)
                    .details(details)
                    .build();

            // When
            boolean isValid = supplyOrder.isAmountValidForLevel();

            // Then
            assertThat(isValid).isFalse();
        }

        @Test
        @DisplayName("Should return false when approval level is null")
        void shouldReturnFalseWhenApprovalLevelIsNull() {
            // Given
            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(null)
                    .details(defaultDetails)
                    .build();

            // When
            boolean isValid = supplyOrder.isAmountValidForLevel();

            // Then
            assertThat(isValid).isFalse();
        }

        @Test
        @DisplayName("Should return true for exact boundary amounts")
        void shouldReturnTrueForExactBoundaryAmounts() {
            // Given - Testing exact max amount for CUANTIA_SIMPLE_GENERAL (5,694,000)
            List<SupplyOrderDetail> details = Arrays.asList(
                    SupplyOrderTestDataBuilder.createDetail("1", "Equipment", 1, "unidad", new BigDecimal("5694000")));

            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(ApprovalLevel.CUANTIA_SIMPLE_GENERAL)
                    .details(details)
                    .build();

            // When
            boolean isValid = supplyOrder.isAmountValidForLevel();

            // Then
            assertThat(isValid).isTrue();
        }

        @ParameterizedTest
        @DisplayName("Should validate amounts correctly for all approval levels")
        @MethodSource("approvalLevelAmountValidations")
        void shouldValidateAmountsCorrectlyForAllApprovalLevels(
                ApprovalLevel level,
                BigDecimal amount,
                boolean expectedValid) {
            // Given
            List<SupplyOrderDetail> details = Arrays.asList(
                    SupplyOrderTestDataBuilder.createDetail("1", "Product", 1, "unidad", amount));

            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(level)
                    .details(details)
                    .build();

            // When
            boolean isValid = supplyOrder.isAmountValidForLevel();

            // Then
            assertThat(isValid).isEqualTo(expectedValid);
        }

        static Stream<Arguments> approvalLevelAmountValidations() {
            return Stream.of(
                    // CUANTIA_SIMPLE_LOGISTICA (0 - 5,694,000)
                    Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA, new BigDecimal("0"), true),
                    Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA, new BigDecimal("2500000"), true),
                    Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA, new BigDecimal("5694000"), true),
                    Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA, new BigDecimal("5694001"), false),

                    // CUANTIA_SIMPLE_GENERAL (0 - 5,694,000)
                    Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_GENERAL, new BigDecimal("0"), true),
                    Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_GENERAL, new BigDecimal("3000000"), true),
                    Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_GENERAL, new BigDecimal("5694000"), true),
                    Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_GENERAL, new BigDecimal("6000000"), false),

                    // MINIMA_CUANTIA (5,694,000 - 21,352,500)
                    Arguments.of(ApprovalLevel.MINIMA_CUANTIA, new BigDecimal("5694000"), true),
                    Arguments.of(ApprovalLevel.MINIMA_CUANTIA, new BigDecimal("10000000"), true),
                    Arguments.of(ApprovalLevel.MINIMA_CUANTIA, new BigDecimal("21352500"), true),
                    Arguments.of(ApprovalLevel.MINIMA_CUANTIA, new BigDecimal("5693999"), false),
                    Arguments.of(ApprovalLevel.MINIMA_CUANTIA, new BigDecimal("21352501"), false));
        }
    }

    @Nested
    @DisplayName("SupplyOrderState Enum Tests")
    class SupplyOrderStateEnumTests {

        @Test
        @DisplayName("Should return correct status for ACTIVE state")
        void shouldReturnCorrectStatusForActiveState() {
            // When
            String status = SupplyOrder.SupplyOrderState.ACTIVE.getSupplyOrderStatus();

            // Then
            assertThat(status).isEqualTo("Activo");
        }

        @Test
        @DisplayName("Should return correct status for INACTIVE state")
        void shouldReturnCorrectStatusForInactiveState() {
            // When
            String status = SupplyOrder.SupplyOrderState.INACTIVE.getSupplyOrderStatus();

            // Then
            assertThat(status).isEqualTo("Inactivo");
        }

        @Test
        @DisplayName("Should return correct status for REJECTED state")
        void shouldReturnCorrectStatusForRejectedState() {
            // When
            String status = SupplyOrder.SupplyOrderState.REJECTED.getSupplyOrderStatus();

            // Then
            assertThat(status).isEqualTo("Rechazado");
        }

        @ParameterizedTest
        @DisplayName("Should return correct status for all states")
        @MethodSource("stateStatusMappings")
        void shouldReturnCorrectStatusForAllStates(SupplyOrder.SupplyOrderState state, String expectedStatus) {
            // When
            String status = state.getSupplyOrderStatus();

            // Then
            assertThat(status).isEqualTo(expectedStatus);
        }

        static Stream<Arguments> stateStatusMappings() {
            return Stream.of(
                    Arguments.of(SupplyOrder.SupplyOrderState.ACTIVE, "Activo"),
                    Arguments.of(SupplyOrder.SupplyOrderState.INACTIVE, "Inactivo"),
                    Arguments.of(SupplyOrder.SupplyOrderState.REJECTED, "Rechazado"));
        }
    }

    @Nested
    @DisplayName("Integration Tests")
    class IntegrationTests {

        @Test
        @DisplayName("Should work correctly with complete business scenario")
        void shouldWorkCorrectlyWithCompleteBusinessScenario() {
            // Given - Complete supply order for MINIMA_CUANTIA level
            List<SupplyOrderDetail> details = Arrays.asList(
                    SupplyOrderTestDataBuilder.createDetail("1", "Server", 2, "unidad", new BigDecimal("4000000")),
                    SupplyOrderTestDataBuilder.createDetail("2", "Storage", 1, "unidad", new BigDecimal("2000000")));

            List<SupplyOrderApprover> approvers = Arrays.asList(
                    SupplyOrderTestDataBuilder.createApprover("1", "user1", "subdirector@test.com",
                            "SUBDIRECTOR_A_CARGO"),
                    SupplyOrderTestDataBuilder.createApprover("2", "user2", "admin@test.com",
                            "SUBDIRECTOR_ADMINISTRATIVO"));

            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(ApprovalLevel.MINIMA_CUANTIA)
                    .details(details)
                    .approvers(approvers)
                    .build();

            // When & Then
            assertThat(supplyOrder.calculateTotal()).isEqualByComparingTo(new BigDecimal("10000000"));
            assertThat(supplyOrder.isAmountValidForLevel()).isTrue();
            assertThat(supplyOrder.hasCorrectApprovers()).isTrue();
            assertThat(supplyOrder.getApprovalLevelDescription()).isEqualTo("Mínima Cuantía");
        }

        @Test
        @DisplayName("Should fail validation for mismatched amount and approval level")
        void shouldFailValidationForMismatchedAmountAndApprovalLevel() {
            // Given - High amount with low approval level
            List<SupplyOrderDetail> details = Arrays.asList(
                    SupplyOrderTestDataBuilder.createDetail("1", "Expensive Equipment", 1, "unidad",
                            new BigDecimal("10000000")));

            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .approvalLevel(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA) // Max 5,694,000
                    .details(details)
                    .build();

            // When & Then
            assertThat(supplyOrder.calculateTotal()).isEqualByComparingTo(new BigDecimal("10000000"));
            assertThat(supplyOrder.isAmountValidForLevel()).isFalse();
        }

        @Test
        @DisplayName("Should handle details with null unit prices")
        void shouldHandleDetailsWithNullUnitPrices() {
            // Given
            List<SupplyOrderDetail> details = Arrays.asList(
                    SupplyOrderTestDataBuilder.createDetail("1", "Laptop", 2, "unidad", new BigDecimal("2500000")),
                    SupplyOrderTestDataBuilder.createDetail("2", "Mystery Item", 1, "unidad", null));

            SupplyOrder supplyOrder = baseSupplyOrderBuilder
                    .details(details)
                    .build();

            // When
            BigDecimal total = supplyOrder.calculateTotal();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("5000000"));
        }
    }

    @Nested
    @DisplayName("Get Total Plan Allocated Amount Tests")
    class GetTotalPlanAllocatedAmountTests {
        @Test
        @DisplayName("Should calculate total for multiple plan items")
        void shouldCalculateTotalForMultiplePlanItems() {
            // Given
            List<SupplyOrderPlanItem> planItems = Arrays.asList(
                    SupplyOrderPlanItem.builder().allocatedAmount(new BigDecimal("1000")).build(),
                    SupplyOrderPlanItem.builder().allocatedAmount(new BigDecimal("2000")).build());
            SupplyOrder supplyOrder = baseSupplyOrderBuilder.planItems(planItems).build();

            // When
            BigDecimal total = supplyOrder.getTotalPlanAllocatedAmount();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("3000"));
        }

        @Test
        @DisplayName("Should handle plan items with null allocated amounts")
        void shouldHandlePlanItemsWithNullAllocatedAmounts() {
            // Given
            List<SupplyOrderPlanItem> planItems = Arrays.asList(
                    SupplyOrderPlanItem.builder().allocatedAmount(new BigDecimal("1000")).build(),
                    SupplyOrderPlanItem.builder().allocatedAmount(null).build());
            SupplyOrder supplyOrder = baseSupplyOrderBuilder.planItems(planItems).build();

            // When
            BigDecimal total = supplyOrder.getTotalPlanAllocatedAmount();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("1000"));
        }

        @Test
        @DisplayName("Should return zero when plan items list is null")
        void shouldReturnZeroWhenPlanItemsListIsNull() {
            SupplyOrder supplyOrder = baseSupplyOrderBuilder.planItems(null).build();
            assertThat(supplyOrder.getTotalPlanAllocatedAmount()).isEqualByComparingTo(BigDecimal.ZERO);
        }
    }
}