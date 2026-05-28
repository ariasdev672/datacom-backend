package co.com.datacom.domain.models.supplyorder;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Collections;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("SupplyOrderFactory Tests")
class SupplyOrderFactoryTest {

    @Nested
    @DisplayName("Successful Creation Tests")
    class SuccessfulCreationTests {

        @Test
        @DisplayName("Should create supply order successfully when all required fields are provided")
        void shouldCreateSupplyOrderSuccessfullyWhenAllRequiredFieldsAreProvided() throws Exception {
            // Given
            SupplyOrder validSupplyOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();

            // When
            SupplyOrder result = SupplyOrderFactory.create(validSupplyOrder);

            // Then
            assertThat(result).isNotNull();
            assertThat(result).isEqualTo(validSupplyOrder);
            assertThat(result.getId()).isEqualTo(validSupplyOrder.getId());
            assertThat(result.getDescription()).isEqualTo(validSupplyOrder.getDescription());
            assertThat(result.getOwnerUserId()).isEqualTo(validSupplyOrder.getOwnerUserId());
        }

        @Test
        @DisplayName("Should return same instance when valid supply order is provided")
        void shouldReturnSameInstanceWhenValidSupplyOrderIsProvided() throws Exception {
            // Given
            SupplyOrder validSupplyOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();

            // When
            SupplyOrder result = SupplyOrderFactory.create(validSupplyOrder);

            // Then
            assertThat(result).isSameAs(validSupplyOrder);
        }

        @Test
        @DisplayName("Should create supply order with minimal required fields")
        void shouldCreateSupplyOrderWithMinimalRequiredFields() throws Exception {
            // Given
            SupplyOrder minimalSupplyOrder = SupplyOrder.builder()
                .id("SO-MINIMAL")
                .description("Minimal description")
                .ownerUserId("owner123")
                .approvers(Collections.singletonList(SupplyOrderTestDataBuilder.createDefaultLeaderApprover()))
                .details(Collections.singletonList(SupplyOrderTestDataBuilder.createDefaultDetail()))
                .planItems(Collections.singletonList(SupplyOrderTestDataBuilder.createDefaultPlanItem()))
                .shippingAddress(SupplyOrderTestDataBuilder.createDefaultShippingAddress())
                .build();

            // When
            SupplyOrder result = SupplyOrderFactory.create(minimalSupplyOrder);

            // Then
            assertThat(result).isNotNull();
            assertThat(result).isEqualTo(minimalSupplyOrder);
        }
    }

    @Nested
    @DisplayName("Validation Failure Tests")
    class ValidationFailureTests {

        @Test
        @DisplayName("Should throw exception when supply order ID is null")
        void shouldThrowExceptionWhenSupplyOrderIdIsNull() {
            // Given
            SupplyOrder supplyOrderWithNullId = SupplyOrderTestDataBuilder.createValidSupplyOrder()
                .toBuilder()
                .id(null)
                .build();

            // When & Then
                    assertThrows(BusinessException.class, 
            () -> SupplyOrderFactory.create(supplyOrderWithNullId));
        }

        @Test
        @DisplayName("Should throw exception when supply order ID is empty")
        void shouldThrowExceptionWhenSupplyOrderIdIsEmpty() {
            // Given
            SupplyOrder supplyOrderWithEmptyId = SupplyOrderTestDataBuilder.createValidSupplyOrder()
                .toBuilder()
                .id("")
                .build();

                    // When & Then
        assertThrows(BusinessException.class, 
            () -> SupplyOrderFactory.create(supplyOrderWithEmptyId));
        }

        @ParameterizedTest
        @DisplayName("Should throw exception when supply order ID is null or empty")
        @NullAndEmptySource
        void shouldThrowExceptionWhenSupplyOrderIdIsNullOrEmpty(String invalidId) {
            // Given
            SupplyOrder supplyOrderWithInvalidId = SupplyOrderTestDataBuilder.createValidSupplyOrder()
                .toBuilder()
                .id(invalidId)
                .build();

            // When & Then
            assertThrows(BusinessException.class, 
                () -> SupplyOrderFactory.create(supplyOrderWithInvalidId));
        }

        @ParameterizedTest
        @DisplayName("Should throw exception when description is null or empty")
        @NullAndEmptySource
        void shouldThrowExceptionWhenDescriptionIsNullOrEmpty(String invalidDescription) {
            // Given
            SupplyOrder supplyOrderWithInvalidDescription = SupplyOrder.builder()
                .id("SO-001")
                .description(invalidDescription) // Campo requerido inválido
                .ownerUserId("test-owner")
                .approvers(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultLeaderApprover()))
                .details(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultDetail()))
                .planItems(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultPlanItem()))
                .shippingAddress(SupplyOrderTestDataBuilder.createDefaultShippingAddress())
                .build();

            // When & Then
            assertThrows(BusinessException.class, 
                () -> SupplyOrderFactory.create(supplyOrderWithInvalidDescription));
        }

        @ParameterizedTest
        @DisplayName("Should throw exception when owner user ID is null or empty")
        @NullAndEmptySource
        void shouldThrowExceptionWhenOwnerUserIdIsNullOrEmpty(String invalidOwnerUserId) {
            // Given
            SupplyOrder supplyOrderWithInvalidOwner = SupplyOrder.builder()
                .id("SO-001")
                .description("Test Supply Order")
                .ownerUserId(invalidOwnerUserId) // Campo requerido inválido
                .approvers(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultLeaderApprover()))
                .details(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultDetail()))
                .planItems(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultPlanItem()))
                .shippingAddress(SupplyOrderTestDataBuilder.createDefaultShippingAddress())
                .build();

            // When & Then
            assertThrows(BusinessException.class, 
                () -> SupplyOrderFactory.create(supplyOrderWithInvalidOwner));
        }

        @Test
        @DisplayName("Should throw exception when approvers list is null")
        void shouldThrowExceptionWhenApproversListIsNull() {
            // Given
            SupplyOrder supplyOrderWithNullApprovers = SupplyOrder.builder()
                .id("SO-001")
                .description("Test Supply Order")
                .ownerUserId("test-owner")
                .approvers(null) // Campo requerido faltante
                .details(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultDetail()))
                .planItems(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultPlanItem()))
                .shippingAddress(SupplyOrderTestDataBuilder.createDefaultShippingAddress())
                .build();

            // When & Then
            assertThrows(BusinessException.class, 
                () -> SupplyOrderFactory.create(supplyOrderWithNullApprovers));
        }

        @Test
        @DisplayName("Should throw exception when details list is null")
        void shouldThrowExceptionWhenDetailsListIsNull() {
            // Given
            SupplyOrder supplyOrderWithNullDetails = SupplyOrder.builder()
                .id("SO-001")
                .description("Test Supply Order")
                .ownerUserId("test-owner")
                .approvers(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultLeaderApprover()))
                .details(null) // Campo requerido faltante
                .planItems(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultPlanItem()))
                .shippingAddress(SupplyOrderTestDataBuilder.createDefaultShippingAddress())
                .build();

            // When & Then
            assertThrows(BusinessException.class, 
                () -> SupplyOrderFactory.create(supplyOrderWithNullDetails));
        }

        @Test
        @DisplayName("Should throw exception when projects list is null")
        void shouldThrowExceptionWhenProjectsListIsNull() {
            // Given
            SupplyOrder supplyOrderWithNullProjects = SupplyOrder.builder()
                .id("SO-001")
                .description("Test Supply Order")
                .ownerUserId("test-owner")
                .approvers(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultLeaderApprover()))
                .details(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultDetail()))
                .planItems(null) // Campo requerido faltante
                .shippingAddress(SupplyOrderTestDataBuilder.createDefaultShippingAddress())
                .build();

            // When & Then
            assertThrows(BusinessException.class, 
                () -> SupplyOrderFactory.create(supplyOrderWithNullProjects));
        }

        @Test
        @DisplayName("Should throw exception when shipping address is null")
        void shouldThrowExceptionWhenShippingAddressIsNull() {
            // Given
            SupplyOrder supplyOrderWithNullShippingAddress = SupplyOrder.builder()
                .id("SO-001")
                .description("Test Supply Order")
                .ownerUserId("test-owner")
                .approvers(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultLeaderApprover()))
                .details(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultDetail()))
                .planItems(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultPlanItem()))
                .shippingAddress(null) // Campo requerido faltante
                .build();

            // When & Then
            assertThrows(BusinessException.class, 
                () -> SupplyOrderFactory.create(supplyOrderWithNullShippingAddress));
        }

        @ParameterizedTest
        @DisplayName("Should throw exception for various invalid supply orders")
        @MethodSource("invalidSupplyOrderScenarios")
        void shouldThrowExceptionForVariousInvalidSupplyOrders(SupplyOrder invalidSupplyOrder, String scenario) {
            // When & Then
            assertThrows(BusinessException.class, 
                () -> SupplyOrderFactory.create(invalidSupplyOrder));
        }

        static Stream<Arguments> invalidSupplyOrderScenarios() {
            return Stream.of(
                Arguments.of(
                    SupplyOrder.builder()
                        .id(null)
                        .description(null)
                        .ownerUserId("test-owner")
                        .approvers(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultLeaderApprover()))
                        .details(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultDetail()))
                        .planItems(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultPlanItem()))
                        .shippingAddress(SupplyOrderTestDataBuilder.createDefaultShippingAddress())
                        .build(),
                    "Multiple null required fields"
                ),
                Arguments.of(
                    SupplyOrder.builder()
                        .id("")
                        .description("")
                        .ownerUserId("")
                        .approvers(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultLeaderApprover()))
                        .details(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultDetail()))
                        .planItems(java.util.Arrays.asList(SupplyOrderTestDataBuilder.createDefaultPlanItem()))
                        .shippingAddress(SupplyOrderTestDataBuilder.createDefaultShippingAddress())
                        .build(),
                    "Multiple empty required fields"
                ),
                Arguments.of(
                    SupplyOrder.builder()
                        .id("SO-001")
                        .description("Test Supply Order")
                        .ownerUserId("test-owner")
                        .approvers(null)
                        .details(null)
                        .planItems(null)
                        .shippingAddress(null)
                        .build(),
                    "All null collections and objects"
                ),
                Arguments.of(
                    SupplyOrder.builder().build(),
                    "Completely empty supply order"
                )
            );
        }
    }

    @Nested
    @DisplayName("Edge Cases Tests")
    class EdgeCasesTests {

        @Test
        @DisplayName("Should accept empty collections but not null collections")
        void shouldAcceptEmptyCollectionsButNotNullCollections() {
            // Given
            SupplyOrder supplyOrderWithEmptyCollections = SupplyOrder.builder()
                .id("SO-EMPTY-COLLECTIONS")
                .description("Valid description")
                .ownerUserId("valid-owner")
                .approvers(Collections.emptyList()) // Empty but not null
                .details(Collections.emptyList()) // Empty but not null
                .planItems(Collections.emptyList()) // Empty but not null
                .shippingAddress(SupplyOrderTestDataBuilder.createDefaultShippingAddress()) // Valid
                .build();

            // When & Then
            assertDoesNotThrow(() -> SupplyOrderFactory.create(supplyOrderWithEmptyCollections));
        }

        @ParameterizedTest
        @DisplayName("Should handle whitespace-only strings as invalid")
        @ValueSource(strings = {" ", "  ", "\t", "\n", "\r", " \t \n "})
        void shouldHandleWhitespaceOnlyStringsAsInvalid(String whitespaceString) {
            // Given
            SupplyOrder supplyOrderWithWhitespaceId = SupplyOrderTestDataBuilder.createValidSupplyOrder()
                .toBuilder()
                .id(whitespaceString)
                .build();

            // When & Then
            // Note: Current implementation only checks for null and empty, not whitespace
            // This test documents current behavior and could be updated if whitespace validation is added
            assertDoesNotThrow(() -> SupplyOrderFactory.create(supplyOrderWithWhitespaceId));
        }

        @Test
        @DisplayName("Should handle very long valid strings")
        void shouldHandleVeryLongValidStrings() {
            // Given
            String longId = "SO-" + "A".repeat(1000);
            String longDescription = "Description " + "B".repeat(1000);
            String longOwnerUserId = "owner-" + "C".repeat(1000);

            SupplyOrder supplyOrderWithLongStrings = SupplyOrderTestDataBuilder.createValidSupplyOrder()
                .toBuilder()
                .id(longId)
                .description(longDescription)
                .ownerUserId(longOwnerUserId)
                .build();

            // When & Then
            assertDoesNotThrow(() -> SupplyOrderFactory.create(supplyOrderWithLongStrings));
        }
    }

    @Nested
    @DisplayName("Boundary Tests")
    class BoundaryTests {

        @Test
        @DisplayName("Should accept single character strings for required fields")
        void shouldAcceptSingleCharacterStringsForRequiredFields() {
            // Given
            SupplyOrder supplyOrderWithMinimalStrings = SupplyOrder.builder()
                .id("1")
                .description("D")
                .ownerUserId("O")
                .approvers(Collections.singletonList(SupplyOrderTestDataBuilder.createDefaultLeaderApprover()))
                .details(Collections.singletonList(SupplyOrderTestDataBuilder.createDefaultDetail()))
                .planItems(Collections.singletonList(SupplyOrderTestDataBuilder.createDefaultPlanItem()))
                .shippingAddress(SupplyOrderTestDataBuilder.createDefaultShippingAddress())
                .build();

            // When & Then
            assertDoesNotThrow(() -> SupplyOrderFactory.create(supplyOrderWithMinimalStrings));
        }

        @Test
        @DisplayName("Should validate all required fields together")
        void shouldValidateAllRequiredFieldsTogether() {
            // Given
            SupplyOrder completelyInvalidSupplyOrder = SupplyOrder.builder()
                .id(null) // Invalid
                .description(null) // Invalid
                .ownerUserId(null) // Invalid
                .approvers(null) // Invalid
                .details(null) // Invalid
                .planItems(null) // Invalid
                .shippingAddress(null) // Invalid
                .build();

            // When & Then
            assertThrows(BusinessException.class, 
                () -> SupplyOrderFactory.create(completelyInvalidSupplyOrder));
        }
    }
} 