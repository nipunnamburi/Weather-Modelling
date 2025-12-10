package Exp1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MultipleFile {

    public static void main(String[] args) {
        String filename = "/Users/nipunnamburi/Library/CloudStorage/GoogleDrive-nnamburi@gitam.in/My Drive/Software Engineering/SE Lab/Exp1/input_multiple.txt";

        try (Scanner fileScanner = new Scanner(new File(filename))) {

            int caseNo = 1;

            while (fileScanner.hasNextDouble()) {
                double a = fileScanner.nextDouble();
                if (!fileScanner.hasNextDouble()) break;
                double b = fileScanner.nextDouble();
                if (!fileScanner.hasNextDouble()) break;
                double c = fileScanner.nextDouble();

                System.out.println("\n--- Case " + caseNo + " ---");
                solveQuadratic(a, b, c);
                caseNo++;
            }

            if (caseNo == 1) {
                System.out.println("No valid (a, b, c) sets found in file.");
            }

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

