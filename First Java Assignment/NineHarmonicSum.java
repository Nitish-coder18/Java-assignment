import java.util.Scanner;

public class NineHarmonicSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a positive integer n: ");
        int n = sc.nextInt();
        
        double sum = 0.0; // Use double to handle fractions
        
        for (int i = 1; i <= n; i++) {
            sum += 1.0 / i; // Make sure to use 1.0 to avoid integer division
        }
        
        System.out.println("The sum of the series is: " + sum);
        
        sc.close();
    }
}
