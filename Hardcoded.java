package Exp1;

public class Hardcoded {
    public static void main(String[] args) {
        solve(1, -3, 2);
    }

    static void solve(double a, double b, double c) {
        if (a == 0) {
            System.out.println("Not a quadratic equation");
            return;
        }

        double d = b * b - 4 * a * c;
        System.out.println("Discriminant = " + d);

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
