// Program TwentyThreeNameInitials: This program prints initials from a full name.
// Example: Input "RAJA RAM MOHAN ROY" → Output: R R M R
import java.util.Scanner;

public class TwentyThreeNameInitials {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter full name: ");
        String name = sc.nextLine();

        String[] words = name.split(" ");
        System.out.print("Initials: ");
        for (String word : words) {
            System.out.print(word.charAt(0) + " ");
        }
        sc.close();
    }
}
