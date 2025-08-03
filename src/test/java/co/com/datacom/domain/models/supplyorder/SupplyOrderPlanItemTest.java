package co.com.datacom.domain.models.supplyorder;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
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
} 