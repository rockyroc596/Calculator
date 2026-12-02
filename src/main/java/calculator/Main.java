
package calculator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in, "UTF-8");

        Calculator calculator = new Calculator();

        try {

            System.out.println("========================");
            System.out.println("      КАЛЬКУЛЯТОР");
            System.out.println("========================");

            System.out.print("Введіть перше число: ");

            double a = Double.parseDouble(
                    scanner.nextLine()
            );

            System.out.print("Введіть друге число: ");

            double b = Double.parseDouble(
                    scanner.nextLine()
            );

            System.out.println("\nДоступні операції:");
            System.out.println("+ Додавання");
            System.out.println("- Віднімання");
            System.out.println("* Множення");
            System.out.println("/ Ділення");

            System.out.print("Виберіть операцію: ");

            String operation = scanner.nextLine().trim();

            double result;

            switch (operation) {

                case "+":
                    result = calculator.add(a, b);
                    break;

                case "-":
                    result = calculator.subtract(a, b);
                    break;

                case "*":
                    result = calculator.multiply(a, b);
                    break;

                case "/":
                    result = calculator.divide(a, b);
                    break;

                default:
                    throw new InvalidInputException(
                            "Невідома арифметична операція."
                    );
            }

            System.out.println("Результат: " + result);

        } catch (NumberFormatException e) {

            System.out.println(
                    "Помилка! Необхідно вводити числа."
            );

        } catch (ArithmeticException e) {

            System.out.println(
                    "Арифметична помилка: " + e.getMessage()
            );

        } catch (InvalidInputException e) {

            System.out.println(
                    "Помилка введення: " + e.getMessage()
            );

        } finally {

            System.out.println(
                    "Обробку запиту завершено."
            );

            scanner.close();
        }
    }
}
