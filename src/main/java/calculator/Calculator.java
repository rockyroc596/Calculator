
package calculator;

public class Calculator {

    // Перевірка коректності вхідних значень
    private void validateInput(double a, double b)
            throws InvalidInputException {

        if (!Double.isFinite(a) || !Double.isFinite(b)) {

            throw new InvalidInputException(
                    "Вхідні значення повинні бути скінченними числами."
            );
        }
    }

    // Додавання
    public double add(double a, double b)
            throws InvalidInputException {

        validateInput(a, b);

        return a + b;
    }

    // Віднімання
    public double subtract(double a, double b)
            throws InvalidInputException {

        validateInput(a, b);

        return a - b;
    }

    // Множення
    public double multiply(double a, double b)
            throws InvalidInputException {

        validateInput(a, b);

        return a * b;
    }

    // Ділення
    public double divide(double a, double b)
            throws InvalidInputException {

        validateInput(a, b);

        if (b == 0) {

            throw new ArithmeticException(
                    "Ділення на нуль неможливе."
            );
        }

        return a / b;
    }
}
