package co.com.datacom.domain.models.supplyplan;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("SupplyPlan Domain Model Tests")
class SupplyPlanTest {

    @Nested
    @DisplayName("Creation Tests")
    class CreationTests {

        @Test
        @DisplayName("Should create supply plan with valid data")
        void shouldCreateSupplyPlanWithValidData() {
            // Given
            Calendar startDate = Calendar.getInstance();
            Calendar endDate = Calendar.getInstance();
            endDate.add(Calendar.MONTH, 6);

            SupplyPlanItem item1 = SupplyPlanItem.builder()
                    .id("ITEM-001")
                    .planId("PLAN-001")
                    .name("Item 1")
                    .description("Description 1")
                    .totalBudget(new BigDecimal("1000000"))
                    .usedBudget(BigDecimal.ZERO)
                    .startDate(startDate)
                    .endDate(endDate)
                    .active(true)
                    .build();

            SupplyPlanItem item2 = SupplyPlanItem.builder()
                    .id("ITEM-002")
                    .planId("PLAN-001")
                    .name("Item 2")
                    .description("Description 2")
                    .totalBudget(new BigDecimal("2000000"))
                    .usedBudget(BigDecimal.ZERO)
                    .startDate(startDate)
                    .endDate(endDate)
                    .active(true)
                    .build();

            // When
            SupplyPlan supplyPlan = SupplyPlan.builder()
                    .id("PLAN-001")
                    .name("Test Plan")
                    .description("Test Description")
                    .ownerId("owner123")
                    .year(2024)
                    .status(SupplyPlanStatus.DRAFT)
                    .startDate(startDate)
                    .endDate(endDate)
                    .items(Arrays.asList(item1, item2))
                    .build();

            // Then
            assertThat(supplyPlan.getId()).isEqualTo("PLAN-001");
            assertThat(supplyPlan.getName()).isEqualTo("Test Plan");
            assertThat(supplyPlan.getOwnerId()).isEqualTo("owner123");
            assertThat(supplyPlan.getYear()).isEqualTo(2024);
            assertThat(supplyPlan.getStatus()).isEqualTo(SupplyPlanStatus.DRAFT);
            assertThat(supplyPlan.getItems()).hasSize(2);
        }

        @Test
        @DisplayName("Should create supply plan without items")
        void shouldCreateSupplyPlanWithoutItems() {
            // Given
            Calendar startDate = Calendar.getInstance();
            Calendar endDate = Calendar.getInstance();
            endDate.add(Calendar.MONTH, 6);

            // When
            SupplyPlan supplyPlan = SupplyPlan.builder()
                    .id("PLAN-001")
                    .name("Test Plan")
                    .description("Test Description")
                    .ownerId("owner123")
                    .year(2024)
                    .status(SupplyPlanStatus.DRAFT)
                    .startDate(startDate)
                    .endDate(endDate)
                    .items(Collections.emptyList())
                    .build();

            // Then
            assertThat(supplyPlan.getItems()).isEmpty();
            assertThat(supplyPlan.getTotalBudget()).isEqualTo(BigDecimal.ZERO);
            assertThat(supplyPlan.getUsedBudget()).isEqualTo(BigDecimal.ZERO);
        }
    }

    @Nested
    @DisplayName("Budget Calculation Tests")
    class BudgetCalculationTests {

        @Test
        @DisplayName("Should calculate total budget correctly")
        void shouldCalculateTotalBudgetCorrectly() {
            // Given
            SupplyPlanItem item1 = SupplyPlanItem.builder()
                    .id("ITEM-001")
                    .planId("PLAN-001")
                    .name("Item 1")
                    .totalBudget(new BigDecimal("1000000"))
                    .usedBudget(new BigDecimal("200000"))
                    .active(true)
                    .build();

            SupplyPlanItem item2 = SupplyPlanItem.builder()
                    .id("ITEM-002")
                    .planId("PLAN-001")
                    .name("Item 2")
                    .totalBudget(new BigDecimal("2000000"))
                    .usedBudget(new BigDecimal("500000"))
                    .active(true)
                    .build();

            SupplyPlan supplyPlan = SupplyPlan.builder()
                    .id("PLAN-001")
                    .name("Test Plan")
                    .items(Arrays.asList(item1, item2))
                    .build();

            // When & Then
            assertThat(supplyPlan.getTotalBudget()).isEqualTo(new BigDecimal("3000000"));
            assertThat(supplyPlan.getUsedBudget()).isEqualTo(new BigDecimal("700000"));
            assertThat(supplyPlan.getAvailableBudget()).isEqualTo(new BigDecimal("2300000"));
        }

        @Test
        @DisplayName("Should handle inactive items in budget calculation")
        void shouldHandleInactiveItemsInBudgetCalculation() {
            // Given
            SupplyPlanItem activeItem = SupplyPlanItem.builder()
                    .id("ITEM-001")
                    .planId("PLAN-001")
                    .name("Active Item")
                    .totalBudget(new BigDecimal("1000000"))
                    .usedBudget(new BigDecimal("200000"))
                    .active(true)
                    .build();

            SupplyPlanItem inactiveItem = SupplyPlanItem.builder()
                    .id("ITEM-002")
                    .planId("PLAN-001")
                    .name("Inactive Item")
                    .totalBudget(new BigDecimal("2000000"))
                    .usedBudget(new BigDecimal("500000"))
                    .active(false)
                    .build();

            SupplyPlan supplyPlan = SupplyPlan.builder()
                    .id("PLAN-001")
                    .name("Test Plan")
                    .items(Arrays.asList(activeItem, inactiveItem))
                    .build();

            // When & Then
            assertThat(supplyPlan.getTotalBudget()).isEqualTo(new BigDecimal("1000000")); // Only active items
            assertThat(supplyPlan.getUsedBudget()).isEqualTo(new BigDecimal("200000")); // Only active items
            assertThat(supplyPlan.getAvailableBudget()).isEqualTo(new BigDecimal("800000"));
        }
    }

    @Nested
    @DisplayName("Status Tests")
    class StatusTests {

        @Test
        @DisplayName("Should check if plan is active")
        void shouldCheckIfPlanIsActive() {
            // Given
            SupplyPlan activePlan = SupplyPlan.builder()
                    .id("PLAN-001")
                    .status(SupplyPlanStatus.ACTIVE)
                    .build();

            SupplyPlan draftPlan = SupplyPlan.builder()
                    .id("PLAN-002")
                    .status(SupplyPlanStatus.DRAFT)
                    .build();

            // When & Then
            assertThat(activePlan.isActive()).isTrue();
            assertThat(draftPlan.isActive()).isFalse();
        }

        @Test
        @DisplayName("Should check if plan can be modified")
        void shouldCheckIfPlanCanBeModified() {
            // Given
            SupplyPlan draftPlan = SupplyPlan.builder()
                    .id("PLAN-001")
                    .status(SupplyPlanStatus.DRAFT)
                    .build();

            SupplyPlan activePlan = SupplyPlan.builder()
                    .id("PLAN-002")
                    .status(SupplyPlanStatus.ACTIVE)
                    .build();

            SupplyPlan completedPlan = SupplyPlan.builder()
                    .id("PLAN-003")
                    .status(SupplyPlanStatus.COMPLETED)
                    .build();

            // When & Then
            assertThat(draftPlan.canBeModified()).isTrue();
            assertThat(activePlan.canBeModified()).isTrue();
            assertThat(completedPlan.canBeModified()).isFalse();
        }
    }
} 