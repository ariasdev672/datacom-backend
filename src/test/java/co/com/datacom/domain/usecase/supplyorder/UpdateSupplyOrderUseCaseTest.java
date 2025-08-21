package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.SupplyOrderTestDataBuilder;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("UpdateSupplyOrderUseCase Tests")
class UpdateSupplyOrderUseCaseTest {

    @Mock
    private SupplyOrderRepository supplyOrderRepository;

    @Mock
    private SupplyPlanRepository supplyPlanRepository;

    @Mock
    private EmailGateway emailGateway;

    private UpdateSupplyOrderUseCase updateSupplyOrderUseCase;

    @BeforeEach
    void setUp() {
        updateSupplyOrderUseCase = new UpdateSupplyOrderUseCase(supplyOrderRepository, supplyPlanRepository,
                emailGateway);
    }

    @Nested
    @DisplayName("Successful Update Tests")
    class SuccessfulUpdateTests {

        @Test
        @DisplayName("Should update supply order successfully with valid data")
        void shouldUpdateSupplyOrderSuccessfullyWithValidData() {
            // Given
            SupplyOrder existingOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();
            SupplyOrder updatedOrder = existingOrder.toBuilder()
                    .description("Descripción actualizada")
                    .build();
            SupplyPlanItem validPlanItem = createValidPlanItem();

            when(supplyOrderRepository.findById("SO-001")).thenReturn(existingOrder);
            when(supplyPlanRepository.findItemById("PLAN-ITEM-001")).thenReturn(Optional.of(validPlanItem));

            // When
            updateSupplyOrderUseCase.execute(updatedOrder);

            // Then
            verify(supplyOrderRepository).findById("SO-001");
            verify(supplyOrderRepository).updateSupplyOrder(any(SupplyOrder.class));
            verify(emailGateway).sendEmail(anyList(), anyString(), anyString());
        }

        @Test
        @DisplayName("Should recalculate allocated amounts when updating")
        void shouldRecalculateAllocatedAmountsWhenUpdating() {
            // Given
            SupplyOrder existingOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();
            SupplyOrder updatedOrder = existingOrder.toBuilder()
                    .notes("Notas actualizadas")
                    .build();
            SupplyPlanItem validPlanItem = createValidPlanItem();

            when(supplyOrderRepository.findById("SO-001")).thenReturn(existingOrder);
            when(supplyPlanRepository.findItemById("PLAN-ITEM-001")).thenReturn(Optional.of(validPlanItem));

            // When
            updateSupplyOrderUseCase.execute(updatedOrder);

            // Then
            verify(supplyOrderRepository).updateSupplyOrder(argThat(order -> order.getPlanItems().stream()
                    .allMatch(planItem -> planItem.getAllocatedAmount() != null &&
                            planItem.getAllocatedAmount().compareTo(BigDecimal.ZERO) > 0)));
        }
    }

    @Nested
    @DisplayName("Validation Error Tests")
    class ValidationErrorTests {

        @Test
        @DisplayName("Should throw exception when supply order is null")
        void shouldThrowExceptionWhenSupplyOrderIsNull() {
            // When & Then
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> updateSupplyOrderUseCase.execute(null));
            assertEquals("La orden de suministro no puede ser nula", exception.getMessage());

            verify(supplyOrderRepository, never()).updateSupplyOrder(any());
        }

        @Test
        @DisplayName("Should throw exception when order ID is null")
        void shouldThrowExceptionWhenOrderIdIsNull() {
            // Given
            SupplyOrder orderWithNullId = SupplyOrderTestDataBuilder.createValidSupplyOrder().toBuilder()
                    .id(null)
                    .build();

            // When & Then
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> updateSupplyOrderUseCase.execute(orderWithNullId));
            assertEquals("El ID de la orden es requerido para la actualización", exception.getMessage());

            verify(supplyOrderRepository, never()).updateSupplyOrder(any());
        }

        @Test
        @DisplayName("Should throw exception when order ID is empty")
        void shouldThrowExceptionWhenOrderIdIsEmpty() {
            // Given
            SupplyOrder orderWithEmptyId = SupplyOrderTestDataBuilder.createValidSupplyOrder().toBuilder()
                    .id("   ")
                    .build();

            // When & Then
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> updateSupplyOrderUseCase.execute(orderWithEmptyId));
            assertEquals("El ID de la orden es requerido para la actualización", exception.getMessage());

            verify(supplyOrderRepository, never()).updateSupplyOrder(any());
        }

        @Test
        @DisplayName("Should throw exception when order doesn't exist")
        void shouldThrowExceptionWhenOrderDoesntExist() {
            // Given
            SupplyOrder validOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();
            when(supplyOrderRepository.findById("SO-001"))
                    .thenThrow(new IllegalArgumentException("Supply order no encontrada con ID: SO-001"));

            // When & Then
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> updateSupplyOrderUseCase.execute(validOrder));
            assertEquals("Supply order no encontrada con ID: SO-001", exception.getMessage());

            verify(supplyOrderRepository, never()).updateSupplyOrder(any());
        }
    }

    @Nested
    @DisplayName("Business Logic Validation Tests")
    class BusinessLogicValidationTests {

        @Test
        @DisplayName("Should throw exception when order has approvals")
        void shouldThrowExceptionWhenOrderHasApprovals() {
            // Given
            SupplyOrder existingOrderWithApprovals = SupplyOrderTestDataBuilder.aSupplyOrder()
                    .withId("SO-001")
                    .withApprovers(java.util.Arrays.asList(
                            SupplyOrderTestDataBuilder.createApprovedApprover("1", "leader123", "leader@test.com",
                                    "LIDER")))
                    .build();
            SupplyOrder updatedOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();

            when(supplyOrderRepository.findById("SO-001")).thenReturn(existingOrderWithApprovals);

            // When & Then
            IllegalStateException exception = assertThrows(IllegalStateException.class,
                    () -> updateSupplyOrderUseCase.execute(updatedOrder));
            assertEquals("No se puede actualizar una orden que ya tiene aprobaciones realizadas",
                    exception.getMessage());

            verify(supplyOrderRepository, never()).updateSupplyOrder(any());
        }

        @Test
        @DisplayName("Should throw exception when plan item not found")
        void shouldThrowExceptionWhenPlanItemNotFound() {
            // Given
            SupplyOrder existingOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();
            SupplyOrder updatedOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();

            when(supplyOrderRepository.findById("SO-001")).thenReturn(existingOrder);
            when(supplyPlanRepository.findItemById("PLAN-ITEM-001")).thenReturn(Optional.empty());

            // When & Then
            assertThrows(BusinessException.class, () -> updateSupplyOrderUseCase.execute(updatedOrder));

            verify(supplyOrderRepository, never()).updateSupplyOrder(any());
        }

        @Test
        @DisplayName("Should throw exception when insufficient funds")
        void shouldThrowExceptionWhenInsufficientFunds() {
            // Given
            SupplyOrder existingOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();
            SupplyOrder updatedOrder = SupplyOrderTestDataBuilder.createMinimaCuantiaSupplyOrder(); // Mayor valor
            SupplyPlanItem planItemWithLowFunds = createPlanItemWithLowFunds();

            when(supplyOrderRepository.findById("SO-MINIMA")).thenReturn(existingOrder);
            when(supplyPlanRepository.findItemById("PLAN-ITEM-001")).thenReturn(Optional.of(planItemWithLowFunds));

            // When & Then
            assertThrows(BusinessException.class, () -> updateSupplyOrderUseCase.execute(updatedOrder));

            verify(supplyOrderRepository, never()).updateSupplyOrder(any());
        }
    }

    @Nested
    @DisplayName("Email Notification Tests")
    class EmailNotificationTests {

        @Test
        @DisplayName("Should send notification even if email fails")
        void shouldSendNotificationEvenIfEmailFails() {
            // Given
            SupplyOrder existingOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();
            SupplyOrder updatedOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();
            SupplyPlanItem validPlanItem = createValidPlanItem();

            when(supplyOrderRepository.findById("SO-001")).thenReturn(existingOrder);
            when(supplyPlanRepository.findItemById("PLAN-ITEM-001")).thenReturn(Optional.of(validPlanItem));
            doThrow(new RuntimeException("Email service error")).when(emailGateway).sendEmail(anyList(), anyString(),
                    anyString());

            // When - Should not throw exception
            assertDoesNotThrow(() -> updateSupplyOrderUseCase.execute(updatedOrder));

            // Then
            verify(supplyOrderRepository).updateSupplyOrder(any(SupplyOrder.class));
            verify(emailGateway).sendEmail(anyList(), anyString(), anyString());
        }
    }

    // Helper methods for test data
    private SupplyPlanItem createValidPlanItem() {
        return SupplyPlanItem.builder()
                .id("PLAN-ITEM-001")
                .name("Plan Item Test")
                .totalBudget(new BigDecimal("10000000"))
                .usedBudget(BigDecimal.ZERO)
                .active(true)
                .build();
    }

    private SupplyPlanItem createPlanItemWithLowFunds() {
        return SupplyPlanItem.builder()
                .id("PLAN-ITEM-001")
                .name("Plan Item Test")
                .totalBudget(new BigDecimal("1000000"))
                .usedBudget(new BigDecimal("900000")) // Fondos insuficientes
                .active(true)
                .build();
    }
}