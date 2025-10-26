package KI_305.Lashta.Lab4;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * Головний клас програми.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        try {
            System.out.print("Введіть значення x: ");
            double x = sc.nextDouble();
            double y = calc.calculate(x);
            System.out.println("Результат: y = " + y);

            try (FileWriter writer = new FileWriter("result.txt")) {
                writer.write("x = " + x + "\n");
                writer.write("y = " + y + "\n");
                System.out.println("Результат записано у result.txt");
            }

        } catch (ArithmeticException e) {
            System.err.println("Помилка обчислення: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Помилка запису у файл: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
