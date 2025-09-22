// Program TwentyEightReverseString: This program reverses words in a string.
// Example: "this is my book" → "book my is this"
import java.util.Scanner;

public class TwentyEightReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        String[] words = str.split(" ");

        System.out.print("Reversed: ");
        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i] + " ");
        }
        sc.close();
    }
}
