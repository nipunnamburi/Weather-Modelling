package Exp1;
import java.util.Scanner;

public class Keyboard {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        sc.close();

        solveQuadratic(a, b, c);
    }

    private static void solveQuadratic(double a, double b, double c) {
        if (a == 0) {
            System.out.println("Not a quadratic equation (a = 0).");
            return;
        }

        double discriminant = b * b - 4 * a * c;
        System.out.println("\nEquation: " + a + "x^2 + " + b + "x + " + c + " = 0");

        if (discriminant > 0) {
            double r1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double r2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.println("Two real roots: " + r1 + ", " + r2);
        } else if (discriminant == 0) {
            double r = -b / (2 * a);
            System.out.println("One real root: " + r);
        } else {
            double real = -b / (2 * a);
            double imag = Math.sqrt(-discriminant) / (2 * a);
            System.out.println("Complex roots: " + real + " ± " + imag + "i");
        }
    }
}

