import java.util.Scanner;

public class TwelveSeriesSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter value of x: ");
        int x = sc.nextInt();
        
        System.out.print("Enter number of terms (n): ");
        int n = sc.nextInt();
        
        double sum = 0.0;
        
        for (int i = 1; i <= n; i++) {
            sum += Math.pow(x, i) / factorial(i);
        }
        
        System.out.println("The sum of the series is: " + sum);
        sc.close();
    }
    
    // Method to calculate factorial
    public static long factorial(int num) {
        long fact = 1;
        for (int i = 1; i <= num; i++) {
            fact *= i;
        }
        return fact;
    }
}
