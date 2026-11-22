import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AverageCalculatorTest {

    private AverageCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new AverageCalculator();
    }

    @Test
    void testAverageOfPositiveNumbers() {
        double[] values = {10.0, 20.0, 30.0, 40.0};
        assertEquals(25.0, calculator.calculateAverage(values), 0.0001);
    }

    @Test
    void testAverageWithNegativeAndDecimalNumbers() {
        double[] values = {-5.5, 2.5, 6.0};
        assertEquals(1.0, calculator.calculateAverage(values), 0.0001);
    }

    @Test
    void testAverageOfSingleNumber() {
        double[] values = {42.0};
        assertEquals(42.0, calculator.calculateAverage(values), 0.0001);
    }

    @Test
    void testEmptyArrayThrowsException() {
        double[] empty = {};
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateAverage(empty));
    }
}