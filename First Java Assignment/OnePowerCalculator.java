// Input x and y calculate xy without using library function.

import java.util.Scanner;

public class OnePowerCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter base (x): ");
        int x = sc.nextInt();
        
        System.out.print("Enter exponent (y): ");
        int y = sc.nextInt();

        // Calculate power
        double result = power(x, y);

        // Output result
        System.out.println(x + " raised to the power " + y + " = " + result);

        sc.close();
    }

    // Method to calculate x^y without using Math.pow
    public static double power(int base, int exp) {
        double result = 1;

        // Handle positive exponent
        for (int i = 0; i < Math.abs(exp); i++) {
            result *= base;
        }

        // Handle negative exponent
        if (exp < 0) {
            result = 1.0 / result;
        }

        return result;
    }
}
