import java.util.Scanner;

public class TenSumOfSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        double sum = 0.0;

        for (int i = 1; i <= n; i++) {
            sum += (double)i / (i + 1);
        }

        System.out.println("The sum of the series is: " + sum);
        sc.close();
    }
}
