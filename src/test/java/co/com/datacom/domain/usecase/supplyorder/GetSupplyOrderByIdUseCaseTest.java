package co.com.datacom.domain.usecase.supplyorder;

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

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("GetSupplyOrderByIdUseCase Tests")
class GetSupplyOrderByIdUseCaseTest {

    @Mock
    private SupplyOrderRepository supplyOrderRepository;

    private GetSupplyOrderByIdUseCase getSupplyOrderByIdUseCase;

    @BeforeEach
    void setUp() {
        getSupplyOrderByIdUseCase = new GetSupplyOrderByIdUseCase(supplyOrderRepository);
    }

    @Nested
    @DisplayName("Successful Retrieval Tests")
    class SuccessfulRetrievalTests {

        @Test
        @DisplayName("Should retrieve supply order successfully with valid ID")
        void shouldRetrieveSupplyOrderSuccessfullyWithValidId() {
            // Given
            String orderId = "SO-001";
            SupplyOrder expectedSupplyOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();
            when(supplyOrderRepository.findById(orderId)).thenReturn(expectedSupplyOrder);

            // When
            SupplyOrder result = getSupplyOrderByIdUseCase.execute(orderId);

            // Then
            assertNotNull(result);
            assertEquals(expectedSupplyOrder.getId(), result.getId());
            assertEquals(expectedSupplyOrder.getDescription(), result.getDescription());
            assertEquals(expectedSupplyOrder.getApprovalLevel(), result.getApprovalLevel());
            verify(supplyOrderRepository).findById(orderId);
        }

        @Test
        @DisplayName("Should handle repository call correctly")
        void shouldHandleRepositoryCallCorrectly() {
            // Given
            String orderId = "SO-TEST-123";
            SupplyOrder expectedSupplyOrder = SupplyOrderTestDataBuilder.createMinimaCuantiaSupplyOrder();
            when(supplyOrderRepository.findById(orderId)).thenReturn(expectedSupplyOrder);

            // When
            SupplyOrder result = getSupplyOrderByIdUseCase.execute(orderId);

            // Then
            assertNotNull(result);
            verify(supplyOrderRepository, times(1)).findById(orderId);
            verifyNoMoreInteractions(supplyOrderRepository);
        }
    }

    @Nested
    @DisplayName("Validation Error Tests")
    class ValidationErrorTests {

        @Test
        @DisplayName("Should throw exception when order ID is null")
        void shouldThrowExceptionWhenOrderIdIsNull() {
            // When & Then
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> getSupplyOrderByIdUseCase.execute(null));
            assertEquals("El ID de la orden es requerido", exception.getMessage());

            verify(supplyOrderRepository, never()).findById(any());
        }

        @Test
        @DisplayName("Should throw exception when order ID is empty")
        void shouldThrowExceptionWhenOrderIdIsEmpty() {
            // When & Then
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> getSupplyOrderByIdUseCase.execute(""));
            assertEquals("El ID de la orden es requerido", exception.getMessage());

            verify(supplyOrderRepository, never()).findById(any());
        }

        @Test
        @DisplayName("Should throw exception when order ID is blank")
        void shouldThrowExceptionWhenOrderIdIsBlank() {
            // When & Then
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> getSupplyOrderByIdUseCase.execute("   "));
            assertEquals("El ID de la orden es requerido", exception.getMessage());

            verify(supplyOrderRepository, never()).findById(any());
        }
    }

    @Nested
    @DisplayName("Repository Error Tests")
    class RepositoryErrorTests {

        @Test
        @DisplayName("Should propagate IllegalArgumentException from repository when order not found")
        void shouldPropagateIllegalArgumentExceptionFromRepositoryWhenOrderNotFound() {
            // Given
            String orderId = "SO-NONEXISTENT";
            String errorMessage = "Supply order no encontrada con ID: " + orderId;
            when(supplyOrderRepository.findById(orderId))
                    .thenThrow(new IllegalArgumentException(errorMessage));

            // When & Then
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> getSupplyOrderByIdUseCase.execute(orderId));
            assertEquals(errorMessage, exception.getMessage());

            verify(supplyOrderRepository).findById(orderId);
        }

        @Test
        @DisplayName("Should wrap generic exceptions in RuntimeException")
        void shouldWrapGenericExceptionsInRuntimeException() {
            // Given
            String orderId = "SO-ERROR";
            String errorMessage = "Database connection error";
            when(supplyOrderRepository.findById(orderId))
                    .thenThrow(new RuntimeException(errorMessage));

            // When & Then
            RuntimeException exception = assertThrows(RuntimeException.class,
                    () -> getSupplyOrderByIdUseCase.execute(orderId));
            assertEquals("Error interno al obtener la orden de suministro", exception.getMessage());
            assertEquals(errorMessage, exception.getCause().getMessage());

            verify(supplyOrderRepository).findById(orderId);
        }

        @Test
        @DisplayName("Should handle unexpected exceptions gracefully")
        void shouldHandleUnexpectedExceptionsGracefully() {
            // Given
            String orderId = "SO-UNEXPECTED";
            when(supplyOrderRepository.findById(orderId))
                    .thenThrow(new NullPointerException("Unexpected error"));

            // When & Then
            RuntimeException exception = assertThrows(RuntimeException.class,
                    () -> getSupplyOrderByIdUseCase.execute(orderId));
            assertEquals("Error interno al obtener la orden de suministro", exception.getMessage());
            assertTrue(exception.getCause() instanceof NullPointerException);

            verify(supplyOrderRepository).findById(orderId);
        }
    }

    @Nested
    @DisplayName("Edge Case Tests")
    class EdgeCaseTests {

        @Test
        @DisplayName("Should handle ID with special characters")
        void shouldHandleIdWithSpecialCharacters() {
            // Given
            String orderId = "SO-2024-001#SPECIAL";
            SupplyOrder expectedSupplyOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();
            when(supplyOrderRepository.findById(orderId)).thenReturn(expectedSupplyOrder);

            // When
            SupplyOrder result = getSupplyOrderByIdUseCase.execute(orderId);

            // Then
            assertNotNull(result);
            verify(supplyOrderRepository).findById(orderId);
        }

        @Test
        @DisplayName("Should handle very long ID")
        void shouldHandleVeryLongId() {
            // Given
            String longId = "SO-" + "A".repeat(100);
            SupplyOrder expectedSupplyOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();
            when(supplyOrderRepository.findById(longId)).thenReturn(expectedSupplyOrder);

            // When
            SupplyOrder result = getSupplyOrderByIdUseCase.execute(longId);

            // Then
            assertNotNull(result);
            verify(supplyOrderRepository).findById(longId);
        }
    }
}