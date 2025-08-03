package co.com.datacom.domain.models.supplyplan;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import java.math.BigDecimal;
import java.util.Calendar;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("SupplyPlanItem Domain Model Tests")
class SupplyPlanItemTest {

    @Nested
    @DisplayName("Creation Tests")
    class CreationTests {

        @Test
        @DisplayName("Should create supply plan item with valid data")
        void shouldCreateSupplyPlanItemWithValidData() {
            // Given
            Calendar startDate = Calendar.getInstance();
            Calendar endDate = Calendar.getInstance();
            endDate.add(Calendar.MONTH, 6);

            // When
            SupplyPlanItem item = SupplyPlanItem.builder()
                    .id("ITEM-001")
                    .planId("PLAN-001")
                    .name("Test Item")
                    .description("Test Description")
                    .totalBudget(new BigDecimal("1000000"))
                    .usedBudget(BigDecimal.ZERO)
                    .startDate(startDate)
                    .endDate(endDate)
                    .active(true)
                    .build();

            // Then
            assertThat(item.getId()).isEqualTo("ITEM-001");
            assertThat(item.getPlanId()).isEqualTo("PLAN-001");
            assertThat(item.getName()).isEqualTo("Test Item");
            assertThat(item.getTotalBudget()).isEqualTo(new BigDecimal("1000000"));
            assertThat(item.getUsedBudget()).isEqualTo(BigDecimal.ZERO);
            assertThat(item.isActive()).isTrue();
        }
    }

    @Nested
    @DisplayName("Budget Calculation Tests")
    class BudgetCalculationTests {

        @Test
        @DisplayName("Should calculate available budget correctly")
        void shouldCalculateAvailableBudgetCorrectly() {
            // Given
            SupplyPlanItem item = SupplyPlanItem.builder()
                    .id("ITEM-001")
                    .planId("PLAN-001")
                    .name("Test Item")
                    .totalBudget(new BigDecimal("1000000"))
                    .usedBudget(new BigDecimal("300000"))
                    .active(true)
                    .build();

            // When & Then
            assertThat(item.getAvailableBudget()).isEqualTo(new BigDecimal("700000"));
        }

        @Test
        @DisplayName("Should handle zero used budget")
        void shouldHandleZeroUsedBudget() {
            // Given
            SupplyPlanItem item = SupplyPlanItem.builder()
                    .id("ITEM-001")
                    .planId("PLAN-001")
                    .name("Test Item")
                    .totalBudget(new BigDecimal("1000000"))
                    .usedBudget(BigDecimal.ZERO)
                    .active(true)
                    .build();

            // When & Then
            assertThat(item.getAvailableBudget()).isEqualTo(new BigDecimal("1000000"));
        }

        @Test
        @DisplayName("Should handle full used budget")
        void shouldHandleFullUsedBudget() {
            // Given
            SupplyPlanItem item = SupplyPlanItem.builder()
                    .id("ITEM-001")
                    .planId("PLAN-001")
                    .name("Test Item")
                    .totalBudget(new BigDecimal("1000000"))
                    .usedBudget(new BigDecimal("1000000"))
                    .active(true)
                    .build();

            // When & Then
            assertThat(item.getAvailableBudget()).isEqualTo(BigDecimal.ZERO);
        }
    }

    @Nested
    @DisplayName("Budget Allocation Tests")
    class BudgetAllocationTests {

        @Test
        @DisplayName("Should allocate amount within available budget")
        void shouldAllocateAmountWithinAvailableBudget() {
            // Given
            SupplyPlanItem item = SupplyPlanItem.builder()
                    .id("ITEM-001")
                    .planId("PLAN-001")
                    .name("Test Item")
                    .totalBudget(new BigDecimal("1000000"))
                    .usedBudget(new BigDecimal("300000"))
                    .active(true)
                    .build();

            BigDecimal amountToAllocate = new BigDecimal("200000");

            // When
            boolean canAllocate = item.canAllocateAmount(amountToAllocate);

            // Then
            assertThat(canAllocate).isTrue();
        }

        @Test
        @DisplayName("Should not allocate amount exceeding available budget")
        void shouldNotAllocateAmountExceedingAvailableBudget() {
            // Given
            SupplyPlanItem item = SupplyPlanItem.builder()
                    .id("ITEM-001")
                    .planId("PLAN-001")
                    .name("Test Item")
                    .totalBudget(new BigDecimal("1000000"))
                    .usedBudget(new BigDecimal("800000"))
                    .active(true)
                    .build();

            BigDecimal amountToAllocate = new BigDecimal("300000"); // Would exceed available 200000

            // When
            boolean canAllocate = item.canAllocateAmount(amountToAllocate);

            // Then
            assertThat(canAllocate).isFalse();
        }

        @Test
        @DisplayName("Should not allocate amount to inactive item")
        void shouldNotAllocateAmountToInactiveItem() {
            // Given
            SupplyPlanItem item = SupplyPlanItem.builder()
                    .id("ITEM-001")
                    .planId("PLAN-001")
                    .name("Test Item")
                    .totalBudget(new BigDecimal("1000000"))
                    .usedBudget(BigDecimal.ZERO)
                    .active(false)
                    .build();

            BigDecimal amountToAllocate = new BigDecimal("100000");

            // When
            boolean canAllocate = item.canAllocateAmount(amountToAllocate);

            // Then
            assertThat(canAllocate).isFalse();
        }
    }

    @Nested
    @DisplayName("Date Validation Tests")
    class DateValidationTests {

        @Test
        @DisplayName("Should validate date within period")
        void shouldValidateDateWithinPeriod() {
            // Given
            Calendar startDate = Calendar.getInstance();
            startDate.add(Calendar.DAY_OF_MONTH, -30);

            Calendar endDate = Calendar.getInstance();
            endDate.add(Calendar.DAY_OF_MONTH, 30);

            SupplyPlanItem item = SupplyPlanItem.builder()
                    .id("ITEM-001")
                    .planId("PLAN-001")
                    .name("Test Item")
                    .startDate(startDate)
                    .endDate(endDate)
                    .active(true)
                    .build();

            Calendar testDate = Calendar.getInstance(); // Current date should be within period

            // When
            boolean isValid = item.isDateInValidPeriod(testDate);

            // Then
            assertThat(isValid).isTrue();
        }

        @Test
        @DisplayName("Should not validate date before start date")
        void shouldNotValidateDateBeforeStartDate() {
            // Given
            Calendar startDate = Calendar.getInstance();
            startDate.add(Calendar.DAY_OF_MONTH, 10);

            Calendar endDate = Calendar.getInstance();
            endDate.add(Calendar.DAY_OF_MONTH, 30);

            SupplyPlanItem item = SupplyPlanItem.builder()
                    .id("ITEM-001")
                    .planId("PLAN-001")
                    .name("Test Item")
                    .startDate(startDate)
                    .endDate(endDate)
                    .active(true)
                    .build();

            Calendar testDate = Calendar.getInstance(); // Current date is before start date

            // When
            boolean isValid = item.isDateInValidPeriod(testDate);

            // Then
            assertThat(isValid).isFalse();
        }

        @Test
        @DisplayName("Should not validate date after end date")
        void shouldNotValidateDateAfterEndDate() {
            // Given
            Calendar startDate = Calendar.getInstance();
            startDate.add(Calendar.DAY_OF_MONTH, -30);

            Calendar endDate = Calendar.getInstance();
            endDate.add(Calendar.DAY_OF_MONTH, -10);

            SupplyPlanItem item = SupplyPlanItem.builder()
                    .id("ITEM-001")
                    .planId("PLAN-001")
                    .name("Test Item")
                    .startDate(startDate)
                    .endDate(endDate)
                    .active(true)
                    .build();

            Calendar testDate = Calendar.getInstance(); // Current date is after end date

            // When
            boolean isValid = item.isDateInValidPeriod(testDate);

            // Then
            assertThat(isValid).isFalse();
        }
    }


} 