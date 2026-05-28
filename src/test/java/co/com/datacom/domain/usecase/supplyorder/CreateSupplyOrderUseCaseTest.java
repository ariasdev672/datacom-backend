package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.supplyorder.*;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.usecase.supplyorder.ManageSupplyOrderUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ManageSupplyOrderUseCase Tests")
class CreateSupplyOrderUseCaseTest {

        @Mock
        private SupplyOrderRepository supplyOrderRepository;

        @Mock
        private SupplyPlanRepository supplyPlanRepository;

        @Mock
        private EmailGateway emailGateway;

        private ManageSupplyOrderUseCase createSupplyOrderUseCase;

        @BeforeEach
        void setUp() {
                createSupplyOrderUseCase = new ManageSupplyOrderUseCase(supplyOrderRepository, supplyPlanRepository,
                                emailGateway);
        }

        @Nested
        @DisplayName("Successful Creation Tests")
        class SuccessfulCreationTests {

                @Test
                @DisplayName("Should create supply order successfully with valid data")
                void shouldCreateSupplyOrderSuccessfullyWithValidData() throws Exception {
                        // Given
                        SupplyOrder validSupplyOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();
                        SupplyPlanItem validPlanItem = createValidPlanItem();

                        when(supplyPlanRepository.findItemById("PLAN-ITEM-001")).thenReturn(Optional.of(validPlanItem));

                        // When
                        createSupplyOrderUseCase.create(validSupplyOrder);

                        // Then
                        verify(supplyOrderRepository).createSupplyOrder(any(SupplyOrder.class));
                        verify(emailGateway).sendEmail(anyList(), anyString(), anyString());
                }

                @Test
                @DisplayName("Should create supply order with multiple plan items")
                void shouldCreateSupplyOrderWithMultiplePlanItems() throws Exception {
                        // Given
                        SupplyOrder supplyOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder()
                                        .toBuilder()
                                        .planItems(Arrays.asList(
                                                        SupplyOrderTestDataBuilder.createPlanItem("1", "PLAN-ITEM-001",
                                                                        60.0,
                                                                        new BigDecimal("1500000")),
                                                        SupplyOrderTestDataBuilder.createPlanItem("2", "PLAN-ITEM-002",
                                                                        40.0,
                                                                        new BigDecimal("1000000"))))
                                        .build();

                        SupplyPlanItem planItem1 = createValidPlanItem();
                        SupplyPlanItem planItem2 = createValidPlanItem();

                        when(supplyPlanRepository.findItemById("PLAN-ITEM-001")).thenReturn(Optional.of(planItem1));
                        when(supplyPlanRepository.findItemById("PLAN-ITEM-002")).thenReturn(Optional.of(planItem2));

                        // When
                        createSupplyOrderUseCase.create(supplyOrder);

                        // Then
                        verify(supplyOrderRepository).createSupplyOrder(any(SupplyOrder.class));
                        verify(emailGateway).sendEmail(anyList(), anyString(), anyString());
                }
        }

        @Nested
        @DisplayName("Validation Failure Tests")
        class ValidationFailureTests {

                @Test
                @DisplayName("Should throw exception when plan items percentages don't sum to 100")
                void shouldThrowExceptionWhenPlanItemsPercentagesDontSumTo100() {
                        // Given
                        SupplyOrder supplyOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder()
                                        .toBuilder()
                                        .planItems(Arrays.asList(
                                                        SupplyOrderTestDataBuilder.createPlanItem("1", "PLAN-ITEM-001",
                                                                        60.0,
                                                                        new BigDecimal("1500000")),
                                                        SupplyOrderTestDataBuilder.createPlanItem("2", "PLAN-ITEM-002",
                                                                        30.0,
                                                                        new BigDecimal("750000")) // Only 90% total
                                        ))
                                        .build();

                        // When & Then
                        assertThrows(BusinessException.class, () -> createSupplyOrderUseCase.create(supplyOrder));
                }

                @Test
                @DisplayName("Should throw exception when supply order is null")
                void shouldThrowExceptionWhenSupplyOrderIsNull() {
                        // When & Then
                        assertThrows(NullPointerException.class, () -> createSupplyOrderUseCase.create(null));
                }
        }

        @Nested
        @DisplayName("Edge Cases Tests")
        class EdgeCasesTests {

                @Test
                @DisplayName("Should handle zero amount supply order")
                void shouldHandleZeroAmountSupplyOrder() throws Exception {
                        // Given
                        SupplyOrder zeroAmountOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder()
                                        .toBuilder()
                                        .details(Collections.singletonList(
                                                        SupplyOrderTestDataBuilder.createDetail("1", "Free Item", 1,
                                                                        "unidad", BigDecimal.ZERO)))
                                        .build();

                        SupplyPlanItem planItem = createValidPlanItem();
                        when(supplyPlanRepository.findItemById("PLAN-ITEM-001")).thenReturn(Optional.of(planItem));

                        // When
                        createSupplyOrderUseCase.create(zeroAmountOrder);

                        // Then
                        verify(supplyOrderRepository).createSupplyOrder(any(SupplyOrder.class));
                        verify(emailGateway).sendEmail(anyList(), anyString(), anyString());
                }
        }

        @Nested
        @DisplayName("Error Handling Tests")
        class ErrorHandlingTests {

                @Test
                @DisplayName("Should handle repository errors gracefully")
                void shouldHandleRepositoryErrorsGracefully() {
                        // Given
                        SupplyOrder supplyOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();

                        when(supplyPlanRepository.findItemById("PLAN-ITEM-001"))
                                        .thenThrow(new RuntimeException("Database error"));

                        // When & Then
                        assertThrows(RuntimeException.class, () -> createSupplyOrderUseCase.create(supplyOrder));
                }
        }

        @Nested
        @DisplayName("Allocated Amount Tests")
        class AllocatedAmountTests {

                @Test
                @DisplayName("Debe calcular y asignar correctamente el allocatedAmount en los planItems")
                void shouldSetAllocatedAmountCorrectlyInPlanItems() {
                        // Given
                        SupplyOrderPlanItem item1 = SupplyOrderPlanItem.builder()
                                        .planItemId("PLAN-ITEM-001")
                                        .percentage(60.0)
                                        .build();
                        SupplyOrderPlanItem item2 = SupplyOrderPlanItem.builder()
                                        .planItemId("PLAN-ITEM-002")
                                        .percentage(40.0)
                                        .build();
                        SupplyOrder order = SupplyOrder.builder()
                                        .id("ORDER-001")
                                        .planItems(Arrays.asList(item1, item2))
                                        .details(Collections.emptyList())
                                        .approvers(Collections.emptyList())
                                        .shippingAddress(null)
                                        .description("")
                                        .ownerUserId("")
                                        .subdireccion("")
                                        .code("")
                                        .approvalLevel(null)
                                        .warranty("")
                                        .notes("")
                                        .build();
                        // Simular el total de la orden
                        BigDecimal orderTotal = new BigDecimal("1000.00");

                        // Agregar detalles para que el total de la orden sea 1000.00
                        SupplyOrderDetail detail = SupplyOrderDetail.builder()
                                        .id("DET-1")
                                        .productName("Test Detail")
                                        .quantity(1)
                                        .unit("unidad")
                                        .unitPrice(new BigDecimal("1000.00"))
                                        .build();
                        order = order.toBuilder().details(Collections.singletonList(detail)).build();
                        // When
                        SupplyOrder result = createSupplyOrderUseCase.setAllocatedAmountToPlanItems(order);
                        // Then
                        assertThat(result.getPlanItems()).hasSize(2);
                        assertThat(result.getPlanItems().get(0).getAllocatedAmount())
                                        .isEqualByComparingTo(new BigDecimal("600.00"));
                        assertThat(result.getPlanItems().get(1).getAllocatedAmount())
                                        .isEqualByComparingTo(new BigDecimal("400.00"));
                }
        }

        // Helper method to create a valid plan item for testing
        private SupplyPlanItem createValidPlanItem() {
                Calendar startDate = Calendar.getInstance();
                startDate.add(Calendar.DAY_OF_MONTH, -30);

                Calendar endDate = Calendar.getInstance();
                endDate.add(Calendar.DAY_OF_MONTH, 30);

                return SupplyPlanItem.builder()
                                .id("PLAN-ITEM-001")
                                .planId("PLAN-001")
                                .name("Test Plan Item")
                                .description("Test Description")
                                .totalBudget(new BigDecimal("5000000"))
                                .usedBudget(BigDecimal.ZERO)
                                .startDate(startDate)
                                .endDate(endDate)
                                .active(true)
                                .build();
        }
}
