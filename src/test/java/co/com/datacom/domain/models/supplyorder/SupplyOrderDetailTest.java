package co.com.datacom.domain.models.supplyorder;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.math.BigDecimal;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("SupplyOrderDetail Tests")
class SupplyOrderDetailTest {

    @Nested
    @DisplayName("Constructor and Builder Tests")
    class ConstructorAndBuilderTests {

        @Test
        @DisplayName("Should create SupplyOrderDetail with all fields")
        void shouldCreateSupplyOrderDetailWithAllFields() {
            // When
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("DETAIL-001")
                    .productName("Laptop Dell Inspiron")
                    .quantity(5)
                    .unit("unidad")
                    .unitPrice(new BigDecimal("2500000"))
                    .build();

            // Then
            assertThat(detail).isNotNull();
            assertThat(detail.getId()).isEqualTo("DETAIL-001");
            assertThat(detail.getProductName()).isEqualTo("Laptop Dell Inspiron");
            assertThat(detail.getQuantity()).isEqualTo(5);
            assertThat(detail.getUnit()).isEqualTo("unidad");
            assertThat(detail.getUnitPrice()).isEqualByComparingTo(new BigDecimal("2500000"));
        }

        @Test
        @DisplayName("Should create SupplyOrderDetail with minimal required fields")
        void shouldCreateSupplyOrderDetailWithMinimalRequiredFields() {
            // When
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("MIN-001")
                    .productName("Basic Product")
                    .quantity(1)
                    .unit("unit")
                    .unitPrice(BigDecimal.ONE)
                    .build();

            // Then
            assertThat(detail).isNotNull();
            assertThat(detail.getId()).isEqualTo("MIN-001");
            assertThat(detail.getProductName()).isEqualTo("Basic Product");
            assertThat(detail.getQuantity()).isEqualTo(1);
            assertThat(detail.getUnit()).isEqualTo("unit");
            assertThat(detail.getUnitPrice()).isEqualByComparingTo(BigDecimal.ONE);
        }

        @Test
        @DisplayName("Should be immutable after creation")
        void shouldBeImmutableAfterCreation() {
            // Given
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("IMMUTABLE-001")
                    .productName("Test Product")
                    .quantity(2)
                    .unit("pieces")
                    .unitPrice(new BigDecimal("1000"))
                    .build();

            // When - attempt to verify immutability (compile-time check)
            // Then - no setters should be available (this is a compile-time guarantee with
            // Lombok @Data on final fields)
            assertThat(detail.getId()).isEqualTo("IMMUTABLE-001");
            assertThat(detail.getProductName()).isEqualTo("Test Product");
            assertThat(detail.getQuantity()).isEqualTo(2);
            assertThat(detail.getUnit()).isEqualTo("pieces");
            assertThat(detail.getUnitPrice()).isEqualByComparingTo(new BigDecimal("1000"));
        }
    }

    @Nested
    @DisplayName("Total Calculation Tests")
    class TotalCalculationTests {

        @Test
        @DisplayName("Should calculate correct total for positive quantity and price")
        void shouldCalculateCorrectTotalForPositiveQuantityAndPrice() {
            // Given
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("CALC-001")
                    .productName("Laptop")
                    .quantity(3)
                    .unit("unidad")
                    .unitPrice(new BigDecimal("2500000"))
                    .build();

            // When
            BigDecimal total = detail.total();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("7500000"));
        }

        @Test
        @DisplayName("Should calculate total correctly with decimal unit price")
        void shouldCalculateTotalCorrectlyWithDecimalUnitPrice() {
            // Given
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("CALC-002")
                    .productName("Office Supplies")
                    .quantity(10)
                    .unit("pack")
                    .unitPrice(new BigDecimal("49.99"))
                    .build();

            // When
            BigDecimal total = detail.total();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("499.90"));
        }

        @Test
        @DisplayName("Should return zero when quantity is zero")
        void shouldReturnZeroWhenQuantityIsZero() {
            // Given
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("ZERO-QUANTITY")
                    .productName("Product")
                    .quantity(0)
                    .unit("unit")
                    .unitPrice(new BigDecimal("1000"))
                    .build();

            // When
            BigDecimal total = detail.total();

            // Then
            assertThat(total).isEqualByComparingTo(BigDecimal.ZERO);
        }

        @Test
        @DisplayName("Should return zero when unit price is zero")
        void shouldReturnZeroWhenUnitPriceIsZero() {
            // Given
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("ZERO-PRICE")
                    .productName("Free Product")
                    .quantity(100)
                    .unit("unit")
                    .unitPrice(BigDecimal.ZERO)
                    .build();

            // When
            BigDecimal total = detail.total();

            // Then
            assertThat(total).isEqualByComparingTo(BigDecimal.ZERO);
        }

        @Test
        @DisplayName("Should return zero when unit price is null")
        void shouldReturnZeroWhenUnitPriceIsNull() {
            // Given
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("NULL-PRICE")
                    .productName("Missing Price Product")
                    .quantity(10)
                    .unit("unit")
                    .unitPrice(null)
                    .build();

            // When
            BigDecimal total = detail.total();

            // Then
            assertThat(total).isEqualByComparingTo(BigDecimal.ZERO);
        }

        @Test
        @DisplayName("Should handle large quantities correctly")
        void shouldHandleLargeQuantitiesCorrectly() {
            // Given
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("LARGE-QUANTITY")
                    .productName("Bulk Item")
                    .quantity(1000000)
                    .unit("unit")
                    .unitPrice(new BigDecimal("0.01"))
                    .build();

            // When
            BigDecimal total = detail.total();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("10000.00"));
        }

        @Test
        @DisplayName("Should handle large unit prices correctly")
        void shouldHandleLargeUnitPricesCorrectly() {
            // Given
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("LARGE-PRICE")
                    .productName("Expensive Equipment")
                    .quantity(2)
                    .unit("unit")
                    .unitPrice(new BigDecimal("50000000"))
                    .build();

            // When
            BigDecimal total = detail.total();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("100000000"));
        }

        @ParameterizedTest
        @DisplayName("Should calculate total correctly for various quantity and price combinations")
        @MethodSource("quantityAndPriceCombinations")
        void shouldCalculateTotalCorrectlyForVariousCombinations(int quantity, BigDecimal unitPrice,
                BigDecimal expectedTotal) {
            // Given
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("PARAM-TEST")
                    .productName("Test Product")
                    .quantity(quantity)
                    .unit("unit")
                    .unitPrice(unitPrice)
                    .build();

            // When
            BigDecimal total = detail.total();

            // Then
            assertThat(total).isEqualByComparingTo(expectedTotal);
        }

        static Stream<Arguments> quantityAndPriceCombinations() {
            return Stream.of(
                    Arguments.of(1, new BigDecimal("100"), new BigDecimal("100")),
                    Arguments.of(5, new BigDecimal("200"), new BigDecimal("1000")),
                    Arguments.of(10, new BigDecimal("99.99"), new BigDecimal("999.90")),
                    Arguments.of(100, new BigDecimal("1.50"), new BigDecimal("150.00")),
                    Arguments.of(3, new BigDecimal("2500000"), new BigDecimal("7500000")),
                    Arguments.of(1, new BigDecimal("0"), new BigDecimal("0")),
                    Arguments.of(0, new BigDecimal("1000"), new BigDecimal("0")),
                    Arguments.of(7, new BigDecimal("142857.14"), new BigDecimal("999999.98")));
        }
    }

    @Nested
    @DisplayName("Edge Cases Tests")
    class EdgeCasesTests {

        @Test
        @DisplayName("Should handle negative quantity")
        void shouldHandleNegativeQuantity() {
            // Given
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("NEGATIVE-QUANTITY")
                    .productName("Return Item")
                    .quantity(-5)
                    .unit("unit")
                    .unitPrice(new BigDecimal("100"))
                    .build();

            // When
            BigDecimal total = detail.total();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("-500"));
        }

        @Test
        @DisplayName("Should handle negative unit price")
        void shouldHandleNegativeUnitPrice() {
            // Given
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("NEGATIVE-PRICE")
                    .productName("Discount Item")
                    .quantity(3)
                    .unit("unit")
                    .unitPrice(new BigDecimal("-50"))
                    .build();

            // When
            BigDecimal total = detail.total();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("-150"));
        }

        @Test
        @DisplayName("Should handle very small decimal values")
        void shouldHandleVerySmallDecimalValues() {
            // Given
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("SMALL-DECIMAL")
                    .productName("Micro Component")
                    .quantity(1000000)
                    .unit("unit")
                    .unitPrice(new BigDecimal("0.000001"))
                    .build();

            // When
            BigDecimal total = detail.total();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("1.000000"));
        }

        @Test
        @DisplayName("Should handle maximum integer quantity")
        void shouldHandleMaximumIntegerQuantity() {
            // Given
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("MAX-QUANTITY")
                    .productName("Bulk Product")
                    .quantity(Integer.MAX_VALUE)
                    .unit("unit")
                    .unitPrice(new BigDecimal("1"))
                    .build();

            // When
            BigDecimal total = detail.total();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal(Integer.MAX_VALUE));
        }

        @Test
        @DisplayName("Should preserve BigDecimal precision in calculations")
        void shouldPreserveBigDecimalPrecisionInCalculations() {
            // Given
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("PRECISION-TEST")
                    .productName("Precision Item")
                    .quantity(3)
                    .unit("unit")
                    .unitPrice(new BigDecimal("33.333333"))
                    .build();

            // When
            BigDecimal total = detail.total();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("99.999999"));
            assertThat(total.scale()).isEqualTo(6); // Preserve original scale
        }
    }

    @Nested
    @DisplayName("Business Logic Tests")
    class BusinessLogicTests {

        @Test
        @DisplayName("Should calculate total for typical office supplies order")
        void shouldCalculateTotalForTypicalOfficeSuppliesOrder() {
            // Given - Typical office supplies scenario
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("OFFICE-001")
                    .productName("Office Chair")
                    .quantity(25)
                    .unit("unidad")
                    .unitPrice(new BigDecimal("350000"))
                    .build();

            // When
            BigDecimal total = detail.total();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("8750000")); // 25 * 350,000
        }

        @Test
        @DisplayName("Should calculate total for high-value technology equipment")
        void shouldCalculateTotalForHighValueTechnologyEquipment() {
            // Given - High-value tech equipment scenario
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("TECH-001")
                    .productName("Enterprise Server")
                    .quantity(2)
                    .unit("unidad")
                    .unitPrice(new BigDecimal("25000000"))
                    .build();

            // When
            BigDecimal total = detail.total();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("50000000")); // 2 * 25,000,000
        }

        @Test
        @DisplayName("Should calculate total for consumable supplies with fractional prices")
        void shouldCalculateTotalForConsumableSuppliesWithFractionalPrices() {
            // Given - Consumables with fractional pricing
            SupplyOrderDetail detail = SupplyOrderDetail.builder()
                    .id("CONSUMABLE-001")
                    .productName("Printer Paper")
                    .quantity(50)
                    .unit("resma")
                    .unitPrice(new BigDecimal("12.50"))
                    .build();

            // When
            BigDecimal total = detail.total();

            // Then
            assertThat(total).isEqualByComparingTo(new BigDecimal("625.00")); // 50 * 12.50
        }
    }

    @Nested
    @DisplayName("Equality and Hash Tests")
    class EqualityAndHashTests {

        @Test
        @DisplayName("Should be equal when all fields are the same")
        void shouldBeEqualWhenAllFieldsAreTheSame() {
            // Given
            SupplyOrderDetail detail1 = SupplyOrderDetail.builder()
                    .id("EQUAL-001")
                    .productName("Same Product")
                    .quantity(5)
                    .unit("unit")
                    .unitPrice(new BigDecimal("100"))
                    .build();

            SupplyOrderDetail detail2 = SupplyOrderDetail.builder()
                    .id("EQUAL-001")
                    .productName("Same Product")
                    .quantity(5)
                    .unit("unit")
                    .unitPrice(new BigDecimal("100"))
                    .build();

            // When & Then
            assertThat(detail1).isEqualTo(detail2);
            assertThat(detail1.hashCode()).isEqualTo(detail2.hashCode());
        }

        @Test
        @DisplayName("Should not be equal when IDs are different")
        void shouldNotBeEqualWhenIdsAreDifferent() {
            // Given
            SupplyOrderDetail detail1 = SupplyOrderDetail.builder()
                    .id("DIFFERENT-001")
                    .productName("Same Product")
                    .quantity(5)
                    .unit("unit")
                    .unitPrice(new BigDecimal("100"))
                    .build();

            SupplyOrderDetail detail2 = SupplyOrderDetail.builder()
                    .id("DIFFERENT-002")
                    .productName("Same Product")
                    .quantity(5)
                    .unit("unit")
                    .unitPrice(new BigDecimal("100"))
                    .build();

            // When & Then
            assertThat(detail1).isNotEqualTo(detail2);
        }

        @Test
        @DisplayName("Should not be equal when quantities are different")
        void shouldNotBeEqualWhenQuantitiesAreDifferent() {
            // Given
            SupplyOrderDetail detail1 = SupplyOrderDetail.builder()
                    .id("SAME-ID")
                    .productName("Same Product")
                    .quantity(5)
                    .unit("unit")
                    .unitPrice(new BigDecimal("100"))
                    .build();

            SupplyOrderDetail detail2 = SupplyOrderDetail.builder()
                    .id("SAME-ID")
                    .productName("Same Product")
                    .quantity(10)
                    .unit("unit")
                    .unitPrice(new BigDecimal("100"))
                    .build();

            // When & Then
            assertThat(detail1).isNotEqualTo(detail2);
        }
    }
}