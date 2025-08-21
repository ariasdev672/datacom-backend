package co.com.datacom.domain.models.supplyorder;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("SupplyOrderPlanItem Domain Model Tests")
class SupplyOrderPlanItemTest {

    @Nested
    @DisplayName("Creation Tests")
    class CreationTests {

        @Test
        @DisplayName("Should create supply order plan item with valid data")
        void shouldCreateSupplyOrderPlanItemWithValidData() {
            // When
            SupplyOrderPlanItem planItem = SupplyOrderPlanItem.builder()
                    .id("PLAN-ITEM-001")
                    .supplyOrderId("ORDER-001")
                    .planItemId("ITEM-001")
                    .percentage(60.0)
                    .allocatedAmount(new BigDecimal("600000"))
                    .build();

            // Then
            assertThat(planItem.getId()).isEqualTo("PLAN-ITEM-001");
            assertThat(planItem.getSupplyOrderId()).isEqualTo("ORDER-001");
            assertThat(planItem.getPlanItemId()).isEqualTo("ITEM-001");
            assertThat(planItem.getPercentage()).isEqualTo(60.0);
            assertThat(planItem.getAllocatedAmount()).isEqualTo(new BigDecimal("600000"));
        }
    }

    @Nested
    @DisplayName("Static Method Tests")
    class StaticMethodTests {

        @Test
        @DisplayName("Should calculate allocated amount correctly")
        void shouldCalculateAllocatedAmountCorrectly() {
            // Given
            BigDecimal orderTotal = new BigDecimal("1000000");
            double percentage = 60.0;

            // When
            BigDecimal allocatedAmount = SupplyOrderPlanItem.calculateAllocatedAmount(orderTotal, percentage);

            // Then
            assertThat(allocatedAmount).isEqualTo(new BigDecimal("600000.00"));
        }

        @Test
        @DisplayName("Should handle zero percentage")
        void shouldHandleZeroPercentage() {
            // Given
            BigDecimal orderTotal = new BigDecimal("1000000");
            double percentage = 0.0;

            // When
            BigDecimal allocatedAmount = SupplyOrderPlanItem.calculateAllocatedAmount(orderTotal, percentage);

            // Then
            assertThat(allocatedAmount).isEqualByComparingTo(BigDecimal.ZERO);
        }

        @Test
        @DisplayName("Should handle 100 percent")
        void shouldHandle100Percent() {
            // Given
            BigDecimal orderTotal = new BigDecimal("1000000");
            double percentage = 100.0;

            // When
            BigDecimal allocatedAmount = SupplyOrderPlanItem.calculateAllocatedAmount(orderTotal, percentage);

            // Then
            assertThat(allocatedAmount).isEqualTo(new BigDecimal("1000000.00"));
        }

        @Test
        @DisplayName("Should handle decimal percentages")
        void shouldHandleDecimalPercentages() {
            // Given
            BigDecimal orderTotal = new BigDecimal("1000000");
            double percentage = 33.33;

            // When
            BigDecimal allocatedAmount = SupplyOrderPlanItem.calculateAllocatedAmount(orderTotal, percentage);

            // Then
            assertThat(allocatedAmount).isEqualTo(new BigDecimal("333300.00"));
        }

        @Test
        @DisplayName("Should handle zero order total")
        void shouldHandleZeroOrderTotal() {
            // Given
            BigDecimal orderTotal = BigDecimal.ZERO;
            double percentage = 50.0;

            // When
            BigDecimal allocatedAmount = SupplyOrderPlanItem.calculateAllocatedAmount(orderTotal, percentage);

            // Then
            assertThat(allocatedAmount).isEqualByComparingTo(BigDecimal.ZERO);
        }
    }

    @Nested
    @DisplayName("Plan Item Description Tests")
    class PlanItemDescriptionTests {

        @Test
        @DisplayName("Should generate description correctly with valid plan and item names")
        void shouldGenerateDescriptionCorrectlyWithValidNames() {
            // Given
            String planName = "Plan General";
            String itemName = "Item Principal";

            // When
            String result = SupplyOrderPlanItem.generateDescription(planName, itemName);

            // Then
            assertThat(result).isEqualTo("Plan General_Item Principal");
        }

        @Test
        @DisplayName("Should handle names with spaces correctly")
        void shouldHandleNamesWithSpacesCorrectly() {
            // Given
            String planName = "  Plan de Compras  ";
            String itemName = "  Item de Equipos  ";

            // When
            String result = SupplyOrderPlanItem.generateDescription(planName, itemName);

            // Then
            assertThat(result).isEqualTo("Plan de Compras_Item de Equipos");
        }

        @Test
        @DisplayName("Should return null when plan name is null")
        void shouldReturnNullWhenPlanNameIsNull() {
            // Given
            String planName = null;
            String itemName = "Item Test";

            // When
            String result = SupplyOrderPlanItem.generateDescription(planName, itemName);

            // Then
            assertThat(result).isNull();
        }

        @Test
        @DisplayName("Should return null when item name is null")
        void shouldReturnNullWhenItemNameIsNull() {
            // Given
            String planName = "Plan Test";
            String itemName = null;

            // When
            String result = SupplyOrderPlanItem.generateDescription(planName, itemName);

            // Then
            assertThat(result).isNull();
        }

        @Test
        @DisplayName("Should return null when both names are null")
        void shouldReturnNullWhenBothNamesAreNull() {
            // When
            String result = SupplyOrderPlanItem.generateDescription(null, null);

            // Then
            assertThat(result).isNull();
        }

        @Test
        @DisplayName("Should validate description correctly when valid")
        void shouldValidateDescriptionCorrectlyWhenValid() {
            // Given
            SupplyOrderPlanItem planItem = SupplyOrderPlanItem.builder()
                    .id("1")
                    .planItemId("PLAN-ITEM-001")
                    .percentage(50.0)
                    .allocatedAmount(new BigDecimal("1000000"))
                    .planItemDescription("Plan Test_Item Test")
                    .build();

            // When
            boolean result = planItem.hasValidDescription();

            // Then
            assertThat(result).isTrue();
        }

        @Test
        @DisplayName("Should validate description as invalid when null")
        void shouldValidateDescriptionAsInvalidWhenNull() {
            // Given
            SupplyOrderPlanItem planItem = SupplyOrderPlanItem.builder()
                    .id("1")
                    .planItemId("PLAN-ITEM-001")
                    .percentage(50.0)
                    .allocatedAmount(new BigDecimal("1000000"))
                    .planItemDescription(null)
                    .build();

            // When
            boolean result = planItem.hasValidDescription();

            // Then
            assertThat(result).isFalse();
        }

        @Test
        @DisplayName("Should validate description as invalid when empty")
        void shouldValidateDescriptionAsInvalidWhenEmpty() {
            // Given
            SupplyOrderPlanItem planItem = SupplyOrderPlanItem.builder()
                    .id("1")
                    .planItemId("PLAN-ITEM-001")
                    .percentage(50.0)
                    .allocatedAmount(new BigDecimal("1000000"))
                    .planItemDescription("")
                    .build();

            // When
            boolean result = planItem.hasValidDescription();

            // Then
            assertThat(result).isFalse();
        }

        @Test
        @DisplayName("Should validate description as invalid when blank")
        void shouldValidateDescriptionAsInvalidWhenBlank() {
            // Given
            SupplyOrderPlanItem planItem = SupplyOrderPlanItem.builder()
                    .id("1")
                    .planItemId("PLAN-ITEM-001")
                    .percentage(50.0)
                    .allocatedAmount(new BigDecimal("1000000"))
                    .planItemDescription("   ")
                    .build();

            // When
            boolean result = planItem.hasValidDescription();

            // Then
            assertThat(result).isFalse();
        }

        @Test
        @DisplayName("Should create plan item with description successfully")
        void shouldCreatePlanItemWithDescriptionSuccessfully() {
            // Given
            String description = "Plan de Equipos_Item de Computadoras";

            // When
            SupplyOrderPlanItem planItem = SupplyOrderPlanItem.builder()
                    .id("1")
                    .supplyOrderId("SO-001")
                    .planItemId("PLAN-ITEM-001")
                    .percentage(75.0)
                    .allocatedAmount(new BigDecimal("3000000"))
                    .planItemDescription(description)
                    .build();

            // Then
            assertThat(planItem.getId()).isEqualTo("1");
            assertThat(planItem.getSupplyOrderId()).isEqualTo("SO-001");
            assertThat(planItem.getPlanItemId()).isEqualTo("PLAN-ITEM-001");
            assertThat(planItem.getPercentage()).isEqualTo(75.0);
            assertThat(planItem.getAllocatedAmount()).isEqualByComparingTo(new BigDecimal("3000000"));
            assertThat(planItem.getPlanItemDescription()).isEqualTo(description);
            assertThat(planItem.hasValidDescription()).isTrue();
        }
    }
}