package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/** Спецификациас гаргасан зааг утгын тестүүд (test-design.md). */
class TicketPricingSpecTest {

    private final TicketPricing tp = new TicketPricing();

    @ParameterizedTest
    @CsvSource({"0, 0", "5, 0", "6, 5000", "17, 5000", "18, 10000", "64, 10000", "65, 4000", "120, 4000"})
    @DisplayName("basePrice: зааг утгууд")
    void basePriceAtBoundaries(int age, int expected) {
        assertEquals(expected, tp.basePrice(age));
    }

    @Test
    @DisplayName("basePrice: -1 нас exception")
    void basePriceNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(-1));
    }

    @Test
    @DisplayName("basePrice: 121 нас exception")
    void basePriceTooOldThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(121));
    }

    @ParameterizedTest
    @CsvSource({"18, false, 1, 10000", "18, true, 9, 12000", "18, false, 10, 8500", "18, true, 10, 10200"})
    @DisplayName("finalPrice: weekend ба бүлгийн дүрмүүд")
    void finalPriceRules(int age, boolean weekend, int group, int expected) {
        assertEquals(expected, tp.finalPrice(age, weekend, group));
    }

    @Test
    @DisplayName("finalPrice: groupSize 0 exception")
    void finalPriceZeroGroupThrows() {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(18, false, 0));
    }
}
