package Exp1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SingleFile {

    public static void main(String[] args) {
        // Change file name/path as needed
        String filename = "/Users/nipunnamburi/Library/CloudStorage/GoogleDrive-nnamburi@gitam.in/My Drive/Software Engineering/SE Lab/Exp1/input_single.txt";

        try (Scanner fileScanner = new Scanner(new File(filename))) {

            if (!fileScanner.hasNextDouble()) {
                System.out.println("File does not contain valid numbers.");
                return;
            }

            double a = fileScanner.nextDouble();
            double b = fileScanner.nextDouble();
            double c = fileScanner.nextDouble();

            solveQuadratic(a, b, c);

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        }
    }

    private static void solveQuadratic(double a, double b, double c) {
        if (a == 0) {
            System.out.println("Not a quadratic equation (a = 0).");
            return;
        }

        double discriminant = b * b - 4 * a * c;
        System.out.println("Equation: " + a + "x^2 + " + b + "x + " + c + " = 0");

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

