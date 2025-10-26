package KI_305.Lashta.Lab4;

/**
 * Клас для обчислення виразу y = sin(x) / ctg(8x)
 */
public class Calculator {
    public double calculate(double x) throws ArithmeticException {
        double sinX = Math.sin(x);
        double tan8X = Math.tan(8 * x);

        if (Math.abs(tan8X) < 1e-10) {
            throw new ArithmeticException("Ділення на нуль: ctg(8x) = 0");
        }

        double ctg8X = 1 / tan8X;
        return sinX / ctg8X;
    }
}
