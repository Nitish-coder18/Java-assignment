import java.util.Scanner;

public class EightSpecialNumber {
    
    // Method to calculate factorial of a digit
    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int temp = num;
        int sum = 0;

        // Calculate sum of factorials of digits
        while (temp > 0) {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        }

        // Check if special number
        if (sum == num) {
            System.out.println(num + " is a Special Number.");
        } else {
            System.out.println(num + " is NOT a Special Number.");
        }
        
        sc.close();
    }
}
