// Program TenA: This program takes 10 numbers in an array and prints the sum of all elements.
import java.util.Scanner;

public class FourteenA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        int sum = 0;

        System.out.println("Enter 10 numbers:");
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        System.out.println("Sum of all elements: " + sum);
        sc.close();
    }
}
