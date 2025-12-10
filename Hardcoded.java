package Exp1;
public class Hardcoded {

    public static void main(String[] args) {
        // Example model: a*t^2 + b*t + c = 0
        double a = 1.0;
        double b = -3.0;
        double c = 2.0;

        solveQuadratic(a, b, c);
    }

    private static void solveQuadratic(double a, double b, double c) {
        if (a == 0) {
            System.out.println("Not a quadratic equation (a = 0).");
            return;
        }

        double discriminant = b * b - 4 * a * c;
        System.out.println("Equation: " + a + "x^2 + " + b + "x + " + c + " = 0");
        System.out.println("Discriminant = " + discriminant);

        if (discriminant > 0) {
            double r1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double r2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.println("Two real roots: " + r1 + " and " + r2);
        } else if (discriminant == 0) {
            double r = -b / (2 * a);
            System.out.println("One real root: " + r);
        } else {
            double real = -b / (2 * a);
            double imag = Math.sqrt(-discriminant) / (2 * a);
            System.out.println("Complex roots: " + real + " + " + imag + "i and "
                    + real + " - " + imag + "i");
        }
    }
}

