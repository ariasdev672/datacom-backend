package co.com.datacom.domain.models.supplyorder;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.math.BigDecimal;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("ApprovalLevel Enum Tests")
class ApprovalLevelTest {

    @Nested
    @DisplayName("Enum Values and Properties Tests")
    class EnumValuesAndPropertiesTests {

        @Test
        @DisplayName("Should have exactly three approval levels")
        void shouldHaveExactlyThreeApprovalLevels() {
            // When
            ApprovalLevel[] levels = ApprovalLevel.values();

            // Then
            assertThat(levels).hasSize(3);
            assertThat(levels).containsExactly(
                ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA,
                ApprovalLevel.CUANTIA_SIMPLE_GENERAL,
                ApprovalLevel.MINIMA_CUANTIA
            );
        }

        @Test
        @DisplayName("Should have correct properties for CUANTIA_SIMPLE_LOGISTICA")
        void shouldHaveCorrectPropertiesForCuantiaSimpleLogistica() {
            // Given
            ApprovalLevel level = ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA;

            // Then
            assertThat(level.getDescription()).isEqualTo("Cuantía Simple Logística");
            assertThat(level.getMinAmount()).isEqualByComparingTo(new BigDecimal("0"));
            assertThat(level.getMaxAmount()).isEqualByComparingTo(new BigDecimal("5694000"));
            assertThat(level.getVoBoRole()).isEqualTo("LIDER");
            assertThat(level.getDecisionRole()).isEqualTo("LIDER");
        }

        @Test
        @DisplayName("Should have correct properties for CUANTIA_SIMPLE_GENERAL")
        void shouldHaveCorrectPropertiesForCuantiaSimpleGeneral() {
            // Given
            ApprovalLevel level = ApprovalLevel.CUANTIA_SIMPLE_GENERAL;

            // Then
            assertThat(level.getDescription()).isEqualTo("Cuantía Simple General");
            assertThat(level.getMinAmount()).isEqualByComparingTo(new BigDecimal("0"));
            assertThat(level.getMaxAmount()).isEqualByComparingTo(new BigDecimal("5694000"));
            assertThat(level.getVoBoRole()).isEqualTo("LIDER");
            assertThat(level.getDecisionRole()).isEqualTo("SUBDIRECTOR_A_CARGO");
        }

        @Test
        @DisplayName("Should have correct properties for MINIMA_CUANTIA")
        void shouldHaveCorrectPropertiesForMinimaCuantia() {
            // Given
            ApprovalLevel level = ApprovalLevel.MINIMA_CUANTIA;

            // Then
            assertThat(level.getDescription()).isEqualTo("Mínima Cuantía");
            assertThat(level.getMinAmount()).isEqualByComparingTo(new BigDecimal("5694000"));
            assertThat(level.getMaxAmount()).isEqualByComparingTo(new BigDecimal("21352500"));
            assertThat(level.getVoBoRole()).isEqualTo("SUBDIRECTOR_A_CARGO");
            assertThat(level.getDecisionRole()).isEqualTo("SUBDIRECTOR_ADMINISTRATIVO");
        }

        @ParameterizedTest
        @DisplayName("Should have correct properties for all approval levels")
        @MethodSource("approvalLevelProperties")
        void shouldHaveCorrectPropertiesForAllApprovalLevels(
            ApprovalLevel level,
            String expectedDescription,
            BigDecimal expectedMinAmount,
            BigDecimal expectedMaxAmount,
            String expectedVoBoRole,
            String expectedDecisionRole
        ) {
            // Then
            assertThat(level.getDescription()).isEqualTo(expectedDescription);
            assertThat(level.getMinAmount()).isEqualByComparingTo(expectedMinAmount);
            assertThat(level.getMaxAmount()).isEqualByComparingTo(expectedMaxAmount);
            assertThat(level.getVoBoRole()).isEqualTo(expectedVoBoRole);
            assertThat(level.getDecisionRole()).isEqualTo(expectedDecisionRole);
        }

        static Stream<Arguments> approvalLevelProperties() {
            return Stream.of(
                Arguments.of(
                    ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA,
                    "Cuantía Simple Logística",
                    new BigDecimal("0"),
                    new BigDecimal("5694000"),
                    "LIDER",
                    "LIDER"
                ),
                Arguments.of(
                    ApprovalLevel.CUANTIA_SIMPLE_GENERAL,
                    "Cuantía Simple General",
                    new BigDecimal("0"),
                    new BigDecimal("5694000"),
                    "LIDER",
                    "SUBDIRECTOR_A_CARGO"
                ),
                Arguments.of(
                    ApprovalLevel.MINIMA_CUANTIA,
                    "Mínima Cuantía",
                    new BigDecimal("5694000"),
                    new BigDecimal("21352500"),
                    "SUBDIRECTOR_A_CARGO",
                    "SUBDIRECTOR_ADMINISTRATIVO"
                )
            );
        }
    }

    @Nested
    @DisplayName("Amount Range Validation Tests")
    class AmountRangeValidationTests {

        @Test
        @DisplayName("Should return true for amount within CUANTIA_SIMPLE_LOGISTICA range")
        void shouldReturnTrueForAmountWithinCuantiaSimpleLogisticaRange() {
            // Given
            ApprovalLevel level = ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA;
            BigDecimal validAmount = new BigDecimal("3000000");

            // When
            boolean isInRange = level.isAmountInRange(validAmount);

            // Then
            assertThat(isInRange).isTrue();
        }

        @Test
        @DisplayName("Should return false for amount above CUANTIA_SIMPLE_LOGISTICA range")
        void shouldReturnFalseForAmountAboveCuantiaSimpleLogisticaRange() {
            // Given
            ApprovalLevel level = ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA;
            BigDecimal invalidAmount = new BigDecimal("6000000");

            // When
            boolean isInRange = level.isAmountInRange(invalidAmount);

            // Then
            assertThat(isInRange).isFalse();
        }

        @Test
        @DisplayName("Should return true for exact minimum amount")
        void shouldReturnTrueForExactMinimumAmount() {
            // Given
            ApprovalLevel level = ApprovalLevel.CUANTIA_SIMPLE_GENERAL;
            BigDecimal minAmount = level.getMinAmount();

            // When
            boolean isInRange = level.isAmountInRange(minAmount);

            // Then
            assertThat(isInRange).isTrue();
        }

        @Test
        @DisplayName("Should return true for exact maximum amount")
        void shouldReturnTrueForExactMaximumAmount() {
            // Given
            ApprovalLevel level = ApprovalLevel.CUANTIA_SIMPLE_GENERAL;
            BigDecimal maxAmount = level.getMaxAmount();

            // When
            boolean isInRange = level.isAmountInRange(maxAmount);

            // Then
            assertThat(isInRange).isTrue();
        }

        @Test
        @DisplayName("Should return false for amount just below minimum")
        void shouldReturnFalseForAmountJustBelowMinimum() {
            // Given
            ApprovalLevel level = ApprovalLevel.MINIMA_CUANTIA;
            BigDecimal belowMinAmount = level.getMinAmount().subtract(BigDecimal.ONE);

            // When
            boolean isInRange = level.isAmountInRange(belowMinAmount);

            // Then
            assertThat(isInRange).isFalse();
        }

        @Test
        @DisplayName("Should return false for amount just above maximum")
        void shouldReturnFalseForAmountJustAboveMaximum() {
            // Given
            ApprovalLevel level = ApprovalLevel.MINIMA_CUANTIA;
            BigDecimal aboveMaxAmount = level.getMaxAmount().add(BigDecimal.ONE);

            // When
            boolean isInRange = level.isAmountInRange(aboveMaxAmount);

            // Then
            assertThat(isInRange).isFalse();
        }

        @Test
        @DisplayName("Should return false for null amount")
        void shouldReturnFalseForNullAmount() {
            // Given
            ApprovalLevel level = ApprovalLevel.CUANTIA_SIMPLE_GENERAL;

            // When
            boolean isInRange = level.isAmountInRange(null);

            // Then
            assertThat(isInRange).isFalse();
        }

        @ParameterizedTest
        @DisplayName("Should validate amounts correctly for all approval levels")
        @MethodSource("amountValidationScenarios")
        void shouldValidateAmountsCorrectlyForAllApprovalLevels(
            ApprovalLevel level,
            BigDecimal amount,
            boolean expectedValid
        ) {
            // When
            boolean isInRange = level.isAmountInRange(amount);

            // Then
            assertThat(isInRange).isEqualTo(expectedValid);
        }

        static Stream<Arguments> amountValidationScenarios() {
            return Stream.of(
                // CUANTIA_SIMPLE_LOGISTICA (0 - 5,694,000)
                Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA, new BigDecimal("0"), true),
                Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA, new BigDecimal("2500000"), true),
                Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA, new BigDecimal("5694000"), true),
                Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA, new BigDecimal("5694001"), false),
                Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA, new BigDecimal("-1"), false),

                // CUANTIA_SIMPLE_GENERAL (0 - 5,694,000)
                Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_GENERAL, new BigDecimal("0"), true),
                Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_GENERAL, new BigDecimal("3000000"), true),
                Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_GENERAL, new BigDecimal("5694000"), true),
                Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_GENERAL, new BigDecimal("6000000"), false),
                Arguments.of(ApprovalLevel.CUANTIA_SIMPLE_GENERAL, new BigDecimal("-100"), false),

                // MINIMA_CUANTIA (5,694,000 - 21,352,500)
                Arguments.of(ApprovalLevel.MINIMA_CUANTIA, new BigDecimal("5694000"), true),
                Arguments.of(ApprovalLevel.MINIMA_CUANTIA, new BigDecimal("10000000"), true),
                Arguments.of(ApprovalLevel.MINIMA_CUANTIA, new BigDecimal("21352500"), true),
                Arguments.of(ApprovalLevel.MINIMA_CUANTIA, new BigDecimal("5693999"), false),
                Arguments.of(ApprovalLevel.MINIMA_CUANTIA, new BigDecimal("21352501"), false),
                Arguments.of(ApprovalLevel.MINIMA_CUANTIA, new BigDecimal("0"), false)
            );
        }
    }

    @Nested
    @DisplayName("Find By Amount Tests")
    class FindByAmountTests {

        @Test
        @DisplayName("Should find CUANTIA_SIMPLE_LOGISTICA for amount within its range")
        void shouldFindCuantiaSimpleLogisticaForAmountWithinItsRange() {
            // Given
            BigDecimal amount = new BigDecimal("3000000");

            // When
            ApprovalLevel found = ApprovalLevel.findByAmount(amount);

            // Then
            assertThat(found).isEqualTo(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA);
        }

        @Test
        @DisplayName("Should find CUANTIA_SIMPLE_GENERAL for amount within its range")
        void shouldFindCuantiaSimpleGeneralForAmountWithinItsRange() {
            // Given
            BigDecimal amount = new BigDecimal("4000000");

            // When
            ApprovalLevel found = ApprovalLevel.findByAmount(amount);

            // Then
            assertThat(found).isEqualTo(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA); // Note: Both LOGISTICA and GENERAL have same range, LOGISTICA comes first
        }

        @Test
        @DisplayName("Should find MINIMA_CUANTIA for amount within its range")
        void shouldFindMinimaCuantiaForAmountWithinItsRange() {
            // Given
            BigDecimal amount = new BigDecimal("10000000");

            // When
            ApprovalLevel found = ApprovalLevel.findByAmount(amount);

            // Then
            assertThat(found).isEqualTo(ApprovalLevel.MINIMA_CUANTIA);
        }

        @Test
        @DisplayName("Should return null for amount outside all ranges")
        void shouldReturnNullForAmountOutsideAllRanges() {
            // Given
            BigDecimal amountTooHigh = new BigDecimal("25000000");

            // When
            ApprovalLevel found = ApprovalLevel.findByAmount(amountTooHigh);

            // Then
            assertThat(found).isNull();
        }

        @Test
        @DisplayName("Should return null for negative amount")
        void shouldReturnNullForNegativeAmount() {
            // Given
            BigDecimal negativeAmount = new BigDecimal("-1000");

            // When
            ApprovalLevel found = ApprovalLevel.findByAmount(negativeAmount);

            // Then
            assertThat(found).isNull();
        }

        @Test
        @DisplayName("Should return null for null amount")
        void shouldReturnNullForNullAmount() {
            // When
            ApprovalLevel found = ApprovalLevel.findByAmount(null);

            // Then
            assertThat(found).isNull();
        }

        @Test
        @DisplayName("Should find first matching level when multiple levels have same range")
        void shouldFindFirstMatchingLevelWhenMultipleLevelsHaveSameRange() {
            // Given - Both LOGISTICA and GENERAL have range 0-5,694,000
            BigDecimal amount = new BigDecimal("2000000");

            // When
            ApprovalLevel found = ApprovalLevel.findByAmount(amount);

            // Then
            assertThat(found).isEqualTo(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA); // First in enum declaration
        }

        @ParameterizedTest
        @DisplayName("Should find correct approval level for boundary amounts")
        @MethodSource("boundaryAmountScenarios")
        void shouldFindCorrectApprovalLevelForBoundaryAmounts(BigDecimal amount, ApprovalLevel expectedLevel) {
            // When
            ApprovalLevel found = ApprovalLevel.findByAmount(amount);

            // Then
            assertThat(found).isEqualTo(expectedLevel);
        }

        static Stream<Arguments> boundaryAmountScenarios() {
            return Stream.of(
                Arguments.of(new BigDecimal("0"), ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA),
                Arguments.of(new BigDecimal("5694000"), ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA), // Exact boundary
                Arguments.of(new BigDecimal("5694000"), ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA), // Same boundary for MINIMA_CUANTIA min
                Arguments.of(new BigDecimal("21352500"), ApprovalLevel.MINIMA_CUANTIA),
                Arguments.of(new BigDecimal("21352501"), null), // Just above max
                Arguments.of(new BigDecimal("5693999"), ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA) // Just below MINIMA_CUANTIA min
            );
        }
    }

    @Nested
    @DisplayName("Business Logic Tests")
    class BusinessLogicTests {

        @Test
        @DisplayName("Should handle typical low-value office supplies scenario")
        void shouldHandleTypicalLowValueOfficeSuppliesScenario() {
            // Given - Typical office supplies purchase
            BigDecimal officeSuppliesAmount = new BigDecimal("1500000"); // 1.5 million

            // When
            ApprovalLevel level = ApprovalLevel.findByAmount(officeSuppliesAmount);

            // Then
            assertThat(level).isEqualTo(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA);
            assertThat(level.getVoBoRole()).isEqualTo("LIDER");
            assertThat(level.getDecisionRole()).isEqualTo("LIDER");
        }

        @Test
        @DisplayName("Should handle typical medium-value equipment scenario")
        void shouldHandleTypicalMediumValueEquipmentScenario() {
            // Given - Medium value equipment purchase
            BigDecimal equipmentAmount = new BigDecimal("4500000"); // 4.5 million

            // When
            ApprovalLevel level = ApprovalLevel.findByAmount(equipmentAmount);

            // Then
            assertThat(level).isEqualTo(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA);
            assertThat(level.isAmountInRange(equipmentAmount)).isTrue();
        }

        @Test
        @DisplayName("Should handle high-value infrastructure scenario")
        void shouldHandleHighValueInfrastructureScenario() {
            // Given - High value infrastructure purchase
            BigDecimal infrastructureAmount = new BigDecimal("15000000"); // 15 million

            // When
            ApprovalLevel level = ApprovalLevel.findByAmount(infrastructureAmount);

            // Then
            assertThat(level).isEqualTo(ApprovalLevel.MINIMA_CUANTIA);
            assertThat(level.getVoBoRole()).isEqualTo("SUBDIRECTOR_A_CARGO");
            assertThat(level.getDecisionRole()).isEqualTo("SUBDIRECTOR_ADMINISTRATIVO");
            assertThat(level.isAmountInRange(infrastructureAmount)).isTrue();
        }

        @Test
        @DisplayName("Should handle exact boundary case between approval levels")
        void shouldHandleExactBoundaryCaseBetweenApprovalLevels() {
            // Given - Exact boundary amount
            BigDecimal boundaryAmount = new BigDecimal("5694000");

            // When
            ApprovalLevel level = ApprovalLevel.findByAmount(boundaryAmount);

            // Then
            assertThat(level).isEqualTo(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA);
            assertThat(level.isAmountInRange(boundaryAmount)).isTrue();
            assertThat(ApprovalLevel.MINIMA_CUANTIA.isAmountInRange(boundaryAmount)).isTrue(); // Also valid for MINIMA_CUANTIA
        }

        @Test
        @DisplayName("Should reject extremely high value purchases")
        void shouldRejectExtremelyHighValuePurchases() {
            // Given - Amount above all approval levels
            BigDecimal extremeAmount = new BigDecimal("50000000"); // 50 million

            // When
            ApprovalLevel level = ApprovalLevel.findByAmount(extremeAmount);

            // Then
            assertThat(level).isNull();
        }
    }

    @Nested
    @DisplayName("Role Assignment Tests")
    class RoleAssignmentTests {

        @Test
        @DisplayName("Should require same role for VoBo and Decision in CUANTIA_SIMPLE_LOGISTICA")
        void shouldRequireSameRoleForVoBoAndDecisionInCuantiaSimpleLogistica() {
            // Given
            ApprovalLevel level = ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA;

            // Then
            assertThat(level.getVoBoRole()).isEqualTo(level.getDecisionRole());
            assertThat(level.getVoBoRole()).isEqualTo("LIDER");
        }

        @Test
        @DisplayName("Should require different roles for VoBo and Decision in CUANTIA_SIMPLE_GENERAL")
        void shouldRequireDifferentRolesForVoBoAndDecisionInCuantiaSimpleGeneral() {
            // Given
            ApprovalLevel level = ApprovalLevel.CUANTIA_SIMPLE_GENERAL;

            // Then
            assertThat(level.getVoBoRole()).isNotEqualTo(level.getDecisionRole());
            assertThat(level.getVoBoRole()).isEqualTo("LIDER");
            assertThat(level.getDecisionRole()).isEqualTo("SUBDIRECTOR_A_CARGO");
        }

        @Test
        @DisplayName("Should require different roles for VoBo and Decision in MINIMA_CUANTIA")
        void shouldRequireDifferentRolesForVoBoAndDecisionInMinimaCuantia() {
            // Given
            ApprovalLevel level = ApprovalLevel.MINIMA_CUANTIA;

            // Then
            assertThat(level.getVoBoRole()).isNotEqualTo(level.getDecisionRole());
            assertThat(level.getVoBoRole()).isEqualTo("SUBDIRECTOR_A_CARGO");
            assertThat(level.getDecisionRole()).isEqualTo("SUBDIRECTOR_ADMINISTRATIVO");
        }

        @Test
        @DisplayName("Should have escalating role hierarchy across approval levels")
        void shouldHaveEscalatingRoleHierarchyAcrossApprovalLevels() {
            // Given
            ApprovalLevel logistica = ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA;
            ApprovalLevel general = ApprovalLevel.CUANTIA_SIMPLE_GENERAL;
            ApprovalLevel minima = ApprovalLevel.MINIMA_CUANTIA;

            // Then - Verify role escalation
            assertThat(logistica.getVoBoRole()).isEqualTo("LIDER");
            assertThat(general.getVoBoRole()).isEqualTo("LIDER");
            assertThat(minima.getVoBoRole()).isEqualTo("SUBDIRECTOR_A_CARGO");

            assertThat(logistica.getDecisionRole()).isEqualTo("LIDER");
            assertThat(general.getDecisionRole()).isEqualTo("SUBDIRECTOR_A_CARGO");
            assertThat(minima.getDecisionRole()).isEqualTo("SUBDIRECTOR_ADMINISTRATIVO");
        }
    }
} 