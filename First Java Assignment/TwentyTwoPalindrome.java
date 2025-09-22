// Program TwentyTwoPalindrome: This program checks if a number is a palindrome.
import java.util.Scanner;

public class TwentyTwoPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt(), rev = 0, temp = num;

        while (num > 0) {
            rev = rev * 10 + num % 10;
            num /= 10;
        }

        if (temp == rev)
            System.out.println("Palindrome number");
        else
            System.out.println("Not a palindrome");
        sc.close();
    }
}
