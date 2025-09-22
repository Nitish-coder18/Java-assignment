// Program TwentySevenNumberToWords: This program converts a number to words.
import java.util.Scanner;

public class TwentySevenNumberToWords {
    static String[] units = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"};
    static String[] tens = {"", "Ten", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};

    static String convert(int n) {
        if (n < 10) return units[n];
        else if (n < 100) return tens[n / 10] + " " + units[n % 10];
        else return "Number too big (demo for 2 digits)";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.println("In words: " + convert(num));
        sc.close();
    }
}
