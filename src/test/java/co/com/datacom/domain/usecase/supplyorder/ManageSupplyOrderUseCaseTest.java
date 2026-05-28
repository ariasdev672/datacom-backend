package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.supplyorder.*;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import co.com.datacom.domain.models.shared.exceptions.BusinessException;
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
import java.util.Date;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ManageSupplyOrderUseCase Tests - Funcionalidad de Actualización")
class ManageSupplyOrderUseCaseTest {

    @Mock
    private SupplyOrderRepository supplyOrderRepository;

    @Mock
    private SupplyPlanRepository supplyPlanRepository;

    @Mock
    private EmailGateway emailGateway;

    private ManageSupplyOrderUseCase manageSupplyOrderUseCase;

    @BeforeEach
    void setUp() {
        manageSupplyOrderUseCase = new ManageSupplyOrderUseCase(supplyOrderRepository, supplyPlanRepository,
                emailGateway);
    }

    @Nested
    @DisplayName("Tests de Determinación Crear vs Actualizar")
    class DeterminationTests {

        @Test
        @DisplayName("Debe crear nueva SupplyOrder cuando no existe en BD")
        void shouldCreateNewSupplyOrderWhenNotExistsInDB() throws Exception {
            // Given
            SupplyOrder newSupplyOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();
            SupplyPlanItem validPlanItem = createValidPlanItem();

            // Simular que no existe en BD
            when(supplyOrderRepository.findById(newSupplyOrder.getId()))
                    .thenThrow(new IllegalArgumentException("Supply order no encontrada"));
            when(supplyPlanRepository.findItemById("PLAN-ITEM-001")).thenReturn(Optional.of(validPlanItem));

            // When
            manageSupplyOrderUseCase.manage(newSupplyOrder);

            // Then
            verify(supplyOrderRepository).createSupplyOrder(any(SupplyOrder.class));
            verify(emailGateway).sendEmail(anyList(), anyString(), anyString());
            verify(supplyOrderRepository, never()).updateSupplyOrder(any());
        }

        @Test
        @DisplayName("Debe actualizar SupplyOrder cuando ya existe en BD")
        void shouldUpdateSupplyOrderWhenExistsInDB() throws Exception {
            // Given
            SupplyOrder existingOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();
            SupplyOrder updatedOrder = existingOrder.toBuilder()
                    .description("Descripción actualizada")
                    .build();
            SupplyPlanItem validPlanItem = createValidPlanItem();

            // Simular que existe en BD
            when(supplyOrderRepository.findById(updatedOrder.getId())).thenReturn(existingOrder);
            when(supplyPlanRepository.findItemById("PLAN-ITEM-001")).thenReturn(Optional.of(validPlanItem));

            // When
            manageSupplyOrderUseCase.manage(updatedOrder);

            // Then
            verify(supplyOrderRepository).updateSupplyOrder(any(SupplyOrder.class));
            verify(supplyOrderRepository, never()).createSupplyOrder(any());
        }
    }

    @Nested
    @DisplayName("Tests de Actualización de SupplyOrder")
    class UpdateSupplyOrderTests {

        @Test
        @DisplayName("Debe conservar aprobaciones existentes al actualizar")
        void shouldPreserveExistingApprovalsWhenUpdating() throws Exception {
            // Given
            SupplyOrderApprover approvedApprover = SupplyOrderTestDataBuilder.createApprovedApprover(
                    "1", "user1", "user1@test.com", "LIDER");
            SupplyOrderApprover pendingApprover = SupplyOrderTestDataBuilder.createApprover(
                    "2", "user2", "user2@test.com", "SUBDIRECTOR_A_CARGO");

            SupplyOrder existingOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder()
                    .toBuilder()
                    .approvers(Arrays.asList(approvedApprover, pendingApprover))
                    .build();

            SupplyOrderApprover newApprover = SupplyOrderTestDataBuilder.createApprover(
                    "3", "user3", "user3@test.com", "SUBDIRECTOR_ADMINISTRATIVO");

            SupplyOrder updatedOrder = existingOrder.toBuilder()
                    .approvers(Arrays.asList(pendingApprover, newApprover))
                    .description("Descripción actualizada")
                    .build();

            SupplyPlanItem validPlanItem = createValidPlanItem();

            when(supplyOrderRepository.findById(updatedOrder.getId())).thenReturn(existingOrder);
            when(supplyPlanRepository.findItemById("PLAN-ITEM-001")).thenReturn(Optional.of(validPlanItem));

            // When
            manageSupplyOrderUseCase.manage(updatedOrder);

            // Then
            verify(supplyOrderRepository).updateSupplyOrder(argThat(order -> {
                // Verificar que el aprobador que ya aprobó se conserva
                boolean hasApprovedApprover = order.getApprovers().stream()
                        .anyMatch(approver -> approver.getUserId().equals("user1") &&
                                approver.getApprovalDate() != null);

                // Verificar que hay un nuevo aprobador
                boolean hasNewApprover = order.getApprovers().stream()
                        .anyMatch(approver -> approver.getUserId().equals("user3"));

                return hasApprovedApprover && hasNewApprover;
            }));

            // Solo debe enviar correo al nuevo aprobador
            verify(emailGateway).sendEmail(
                    eq(Arrays.asList("user3@test.com")),
                    anyString(),
                    contains("ACTUALIZADA"));
        }

        @Test
        @DisplayName("Debe devolver presupuesto de planItems removidos")
        void shouldReturnBudgetForRemovedPlanItems() throws Exception {
            // Given
            SupplyOrderPlanItem existingItem1 = SupplyOrderTestDataBuilder.createPlanItem(
                    "1", "PLAN-ITEM-001", 60.0, new BigDecimal("1500000"));
            SupplyOrderPlanItem existingItem2 = SupplyOrderTestDataBuilder.createPlanItem(
                    "2", "PLAN-ITEM-002", 40.0, new BigDecimal("1000000"));

            SupplyOrder existingOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder()
                    .toBuilder()
                    .planItems(Arrays.asList(existingItem1, existingItem2))
                    .build();

            // Solo mantener el primer item en la actualización
            SupplyOrderPlanItem updatedItem1 = SupplyOrderTestDataBuilder.createPlanItem(
                    "1", "PLAN-ITEM-001", 100.0, new BigDecimal("2500000"));

            SupplyOrder updatedOrder = existingOrder.toBuilder()
                    .planItems(Arrays.asList(updatedItem1))
                    .build();

            SupplyPlanItem validPlanItem = createValidPlanItem();

            when(supplyOrderRepository.findById(updatedOrder.getId())).thenReturn(existingOrder);
            when(supplyPlanRepository.findItemById("PLAN-ITEM-001")).thenReturn(Optional.of(validPlanItem));

            // When
            manageSupplyOrderUseCase.manage(updatedOrder);

            // Then
            // Verificar que se devuelve el presupuesto del item removido (cantidad
            // negativa)
            verify(supplyPlanRepository).updateItemUsedBudget("PLAN-ITEM-002", new BigDecimal("-1000000"));
            verify(supplyOrderRepository).updateSupplyOrder(any(SupplyOrder.class));
        }

        @Test
        @DisplayName("No debe enviar correo si no hay nuevos aprobadores")
        void shouldNotSendEmailIfNoNewApprovers() throws Exception {
            // Given
            SupplyOrder existingOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();
            SupplyOrder updatedOrder = existingOrder.toBuilder()
                    .description("Descripción actualizada")
                    .build(); // Mismos aprobadores

            SupplyPlanItem validPlanItem = createValidPlanItem();

            when(supplyOrderRepository.findById(updatedOrder.getId())).thenReturn(existingOrder);
            when(supplyPlanRepository.findItemById("PLAN-ITEM-001")).thenReturn(Optional.of(validPlanItem));

            // When
            manageSupplyOrderUseCase.manage(updatedOrder);

            // Then
            // No debe enviar correo ya que no hay nuevos aprobadores
            verify(emailGateway, never()).sendEmail(anyList(), anyString(), anyString());
            verify(supplyOrderRepository).updateSupplyOrder(any(SupplyOrder.class));
        }

        @Test
        @DisplayName("Debe fallar si la orden está completamente aprobada")
        void shouldFailIfOrderIsCompletelyApproved() {
            // Given
            SupplyOrderApprover approved1 = SupplyOrderTestDataBuilder.createApprovedApprover(
                    "1", "user1", "user1@test.com", "LIDER");
            SupplyOrderApprover approved2 = SupplyOrderTestDataBuilder.createApprovedApprover(
                    "2", "user2", "user2@test.com", "SUBDIRECTOR_A_CARGO");

            SupplyOrder fullyApprovedOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder()
                    .toBuilder()
                    .approvers(Arrays.asList(approved1, approved2))
                    .build();

            SupplyOrder updateAttempt = fullyApprovedOrder.toBuilder()
                    .description("Intento de actualización")
                    .build();

            when(supplyOrderRepository.findById(updateAttempt.getId())).thenReturn(fullyApprovedOrder);

            // When & Then
            assertThrows(BusinessException.class, () -> {
                manageSupplyOrderUseCase.manage(updateAttempt);
            });

            verify(supplyOrderRepository, never()).updateSupplyOrder(any());
        }
    }

    @Nested
    @DisplayName("Tests de Método Create (Compatibilidad)")
    class CreateMethodCompatibilityTests {

        @Test
        @DisplayName("Método create() debe mantener compatibilidad con tests existentes")
        void createMethodShouldMaintainCompatibility() throws Exception {
            // Given
            SupplyOrder validSupplyOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();
            SupplyPlanItem validPlanItem = createValidPlanItem();

            when(supplyPlanRepository.findItemById("PLAN-ITEM-001")).thenReturn(Optional.of(validPlanItem));

            // When
            manageSupplyOrderUseCase.create(validSupplyOrder);

            // Then
            verify(supplyOrderRepository).createSupplyOrder(any(SupplyOrder.class));
            verify(emailGateway).sendEmail(anyList(), anyString(), anyString());
        }
    }

    @Nested
    @DisplayName("Tests de Clases de Apoyo")
    class SupportClassesTests {

        @Test
        @DisplayName("PlanItemDifferences debe encapsular diferencias correctamente")
        void planItemDifferencesShouldEncapsulateDifferencesCorrectly() {
            // Given
            SupplyOrderPlanItem removedItem = SupplyOrderTestDataBuilder.createPlanItem(
                    "1", "PLAN-ITEM-001", 50.0, new BigDecimal("1000000"));
            SupplyOrderPlanItem addedItem = SupplyOrderTestDataBuilder.createPlanItem(
                    "2", "PLAN-ITEM-002", 50.0, new BigDecimal("1000000"));

            ManageSupplyOrderUseCase.PlanItemChange change = new ManageSupplyOrderUseCase.PlanItemChange(removedItem,
                    addedItem, new BigDecimal("500000"));

            // When
            ManageSupplyOrderUseCase.PlanItemDifferences differences = new ManageSupplyOrderUseCase.PlanItemDifferences(
                    Arrays.asList(removedItem),
                    Arrays.asList(addedItem),
                    Arrays.asList(change));

            // Then
            assertThat(differences.getRemovedItems()).hasSize(1);
            assertThat(differences.getAddedItems()).hasSize(1);
            assertThat(differences.getModifiedItems()).hasSize(1);
            assertThat(differences.getModifiedItems().get(0).getAmountDifference())
                    .isEqualByComparingTo(new BigDecimal("500000"));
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