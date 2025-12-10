package Exp1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MultipleFile {
    public static void main(String[] args) {
        String file = "/Users/nipunnamburi/Library/CloudStorage/GoogleDrive-nnamburi@gitam.in/My Drive/Software Engineering/SE Lab/Exp1/input_multiple.txt";

        try (Scanner sc = new Scanner(new File(file))) {
            int i = 1;

            while (sc.hasNextDouble()) {
                double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();
                System.out.println("\n--- Case " + i++ + " ---");

                if (a == 0) {
                    System.out.println("Not a quadratic equation");
                    continue;
                }

                double d = b * b - 4 * a * c;
                System.out.println("Equation: " + a + "x^2 + " + b + "x + " + c + " = 0");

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
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }
    }
}
