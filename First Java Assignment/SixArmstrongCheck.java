import java.util.Scanner;

public class SixArmstrongCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        sc.close();

        int original = num;
        int sum = 0;
        int digits = String.valueOf(num).length(); // Number of digits

        while (num != 0) {
            int digit = num % 10;
            sum += Math.pow(digit, digits); // Raise digit to power of digits
            num = num / 10;
        }

        if (sum == original) {
            System.out.println(original + " is an Armstrong number.");
        } else {
            System.out.println(original + " is not an Armstrong number.");
        }
    }
}
