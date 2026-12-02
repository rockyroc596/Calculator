
package calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    // Перевірка додавання
    @Test
    void testAdd() throws InvalidInputException {

        assertEquals(
                15.0,
                calculator.add(10, 5),
                0.001
        );
    }

    // Перевірка віднімання
    @Test
    void testSubtract() throws InvalidInputException {

        assertEquals(
                5.0,
                calculator.subtract(10, 5),
                0.001
        );
    }

    // Перевірка множення
    @Test
    void testMultiply() throws InvalidInputException {

        assertEquals(
                50.0,
                calculator.multiply(10, 5),
                0.001
        );
    }

    // Перевірка ділення
    @Test
    void testDivide() throws InvalidInputException {

        assertEquals(
                2.0,
                calculator.divide(10, 5),
                0.001
        );
    }

    // Перевірка ділення на нуль
    @Test
    void testDivisionByZero() {

        assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(10, 0)
        );
    }

    // Перевірка введення тексту замість числа
    @Test
    void testInvalidNumberFormat() {

        assertThrows(
                NumberFormatException.class,
                () -> Double.parseDouble("abc")
        );
    }

    // Перевірка некоректних даних при додаванні
    @Test
    void testInvalidAddition() {

        assertThrows(
                InvalidInputException.class,
                () -> calculator.add(Double.NaN, 5)
        );
    }

    // Перевірка некоректних даних при відніманні
    @Test
    void testInvalidSubtraction() {

        assertThrows(
                InvalidInputException.class,
                () -> calculator.subtract(
                        Double.POSITIVE_INFINITY, 5)
        );
    }

    // Перевірка некоректних даних при множенні
    @Test
    void testInvalidMultiplication() {

        assertThrows(
                InvalidInputException.class,
                () -> calculator.multiply(
                        10, Double.NaN)
        );
    }

    // Перевірка некоректних даних при діленні
    @Test
    void testInvalidDivision() {

        assertThrows(
                InvalidInputException.class,
                () -> calculator.divide(
                        10, Double.NEGATIVE_INFINITY)
        );
    }
}
