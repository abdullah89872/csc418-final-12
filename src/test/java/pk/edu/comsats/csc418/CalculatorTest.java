
package pk.edu.comsats.csc418;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void addsTwoNumbers() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void subtractsTwoNumbers() {
        assertEquals(4, calc.subtract(9, 5));
    }

    @Test
    void multipliesTwoNumbers() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    void dividesTwoNumbers() {
        assertEquals(3, calc.divide(10, 3));
    }

    @Test
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.divide(1, 0));
    }

    // Personalised score tests

    @Test
    void scoreWithInputFive() {
        assertEquals(37, calc.score(5));
    }

    @Test
    void scoreWithInputTen() {
        assertEquals(62, calc.score(10));
    }

    @Test
    void scoreWithInputZero() {
        assertEquals(12, calc.score(0));
    }
}
