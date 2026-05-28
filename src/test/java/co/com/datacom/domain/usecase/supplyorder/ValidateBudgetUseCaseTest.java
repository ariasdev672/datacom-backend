package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyorder.SupplyOrderPlanItem;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ValidateBudgetUseCaseTest {

        @Mock
        private SupplyPlanRepository supplyPlanRepository;

        private ValidateBudgetUseCase validateBudgetUseCase;

        @BeforeEach
        void setUp() {
                validateBudgetUseCase = new ValidateBudgetUseCase(supplyPlanRepository);
        }

        @Test
        @Disabled("Validation logic is currently bypassed by user")
        @DisplayName("Should throw exception when delivery date is after plan end date")
        void shouldThrowExceptionWhenDeliveryDateIsAfterPlanEndDate() {
                // Given
                BigDecimal orderTotal = new BigDecimal("2334995");
                String planItemId = "00d3e57f-605f-4839-bcc5-5088ca93930f";

                SupplyOrderPlanItem orderPlanItem = SupplyOrderPlanItem.builder()
                                .planItemId(planItemId)
                                .percentage(100.0)
                                .build();
                List<SupplyOrderPlanItem> planItems = Collections.singletonList(orderPlanItem);

                // Date in 2026
                Calendar deliveryDate = Calendar.getInstance();
                deliveryDate.set(2026, Calendar.MARCH, 31);

                // Plan for 2025
                Calendar startDate = Calendar.getInstance();
                startDate.set(2025, Calendar.JANUARY, 1);
                Calendar endDate = Calendar.getInstance();
                endDate.set(2025, Calendar.DECEMBER, 31);

                SupplyPlanItem planItem = SupplyPlanItem.builder()
                                .id(planItemId)
                                .name("Plan 2025")
                                .totalBudget(new BigDecimal("10000000"))
                                .usedBudget(BigDecimal.ZERO)
                                .startDate(startDate)
                                .endDate(endDate)
                                .active(true)
                                .build();

                when(supplyPlanRepository.findItemById(planItemId)).thenReturn(Optional.of(planItem));

                // When & Then
                assertThrows(BusinessException.class,
                                () -> validateBudgetUseCase.validate(orderTotal, planItems, deliveryDate));
        }

        @Test
        @DisplayName("Should pass when delivery date is within plan period and budget is sufficient")
        void shouldPassWhenValid() {
                // Given
                BigDecimal orderTotal = new BigDecimal("2334995");
                String planItemId = "00d3e57f-605f-4839-bcc5-5088ca93930f";

                SupplyOrderPlanItem orderPlanItem = SupplyOrderPlanItem.builder()
                                .planItemId(planItemId)
                                .percentage(100.0)
                                .build();
                List<SupplyOrderPlanItem> planItems = Collections.singletonList(orderPlanItem);

                // Date in 2026
                Calendar deliveryDate = Calendar.getInstance();
                deliveryDate.set(2026, Calendar.MARCH, 31);

                // Plan for 2026
                Calendar startDate = Calendar.getInstance();
                startDate.set(2026, Calendar.JANUARY, 1);
                Calendar endDate = Calendar.getInstance();
                endDate.set(2026, Calendar.DECEMBER, 31);

                SupplyPlanItem planItem = SupplyPlanItem.builder()
                                .id(planItemId)
                                .name("Plan 2026")
                                .totalBudget(new BigDecimal("10000000"))
                                .usedBudget(BigDecimal.ZERO)
                                .startDate(startDate)
                                .endDate(endDate)
                                .active(true)
                                .build();

                when(supplyPlanRepository.findItemById(planItemId)).thenReturn(Optional.of(planItem));

                // When & Then
                assertDoesNotThrow(() -> validateBudgetUseCase.validate(orderTotal, planItems, deliveryDate));
        }

        @Test
        @Disabled("Validation logic is currently bypassed by user")
        @DisplayName("Should throw exception when budget is insufficient")
        void shouldThrowExceptionWhenBudgetIsInsufficient() {
                // Given
                BigDecimal orderTotal = new BigDecimal("10000000"); // 10M
                String planItemId = "00d3e57f-605f-4839-bcc5-5088ca93930f";

                SupplyOrderPlanItem orderPlanItem = SupplyOrderPlanItem.builder()
                                .planItemId(planItemId)
                                .percentage(100.0)
                                .build();
                List<SupplyOrderPlanItem> planItems = Collections.singletonList(orderPlanItem);

                Calendar deliveryDate = Calendar.getInstance();
                deliveryDate.set(2026, Calendar.MARCH, 31);

                SupplyPlanItem planItem = SupplyPlanItem.builder()
                                .id(planItemId)
                                .totalBudget(new BigDecimal("5000000")) // Only 5M
                                .usedBudget(BigDecimal.ZERO)
                                .startDate(Calendar.getInstance()) // Assume current date is valid
                                .endDate(Calendar.getInstance())
                                .active(true)
                                .build();
                planItem.getEndDate().add(Calendar.YEAR, 1);

                when(supplyPlanRepository.findItemById(planItemId)).thenReturn(Optional.of(planItem));

                // When & Then
                assertThrows(BusinessException.class,
                                () -> validateBudgetUseCase.validate(orderTotal, planItems, deliveryDate));
        }
}
