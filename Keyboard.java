package Exp1;
import java.util.Scanner;

public class Keyboard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a, b, c: ");
        double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();
        sc.close();

        if (a == 0) {
            System.out.println("Not a quadratic equation");
            return;
        }

        double d = b * b - 4 * a * c;
        System.out.println("\nEquation: " + a + "x^2 + " + b + "x + " + c + " = 0");

        if (d > 0)
            System.out.println("Roots: " +
                    ((-b + Math.sqrt(d)) / (2 * a)) + ", " +
                    ((-b - Math.sqrt(d)) / (2 * a)));
        else if (d == 0)
            System.out.println("Root: " + (-b / (2 * a)));
        else
            System.out.println("Roots: " +
                    (-b / (2 * a)) + " ± " +
                    (Math.sqrt(-d) / (2 * a)) + "i");
    }
}
