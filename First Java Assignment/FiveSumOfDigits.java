import java.util.Scanner;

public class FiveSumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        sc.close();

        int sum = 0;
        int original = num;

        while (num != 0) {
            int digit = num % 10; // last digit
            sum += digit;         // add to sum
            num = num / 10;       // remove last digit
        }

        System.out.println("Sum of digits of " + original + " is: " + sum);
    }
}
