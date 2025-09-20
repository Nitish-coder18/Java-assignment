import java.util.Scanner;

public class FourReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        sc.close();

        int reversed = 0;
        int original = num;

        while (num != 0) {
            int digit = num % 10; // get last digit
            reversed = reversed * 10 + digit; // append digit
            num = num / 10; // remove last digit
        }

        System.out.println("Reverse of " + original + " is: " + reversed);
    }
}
