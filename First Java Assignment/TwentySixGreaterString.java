// Program TwentySixGreaterString: This program accepts two strings
// and prints the alphabetically greater one.
import java.util.Scanner;

public class TwentySixGreaterString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();
        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        if (s1.compareTo(s2) > 0)
            System.out.println("Greater string: " + s1);
        else if (s1.compareTo(s2) < 0)
            System.out.println("Greater string: " + s2);
        else
            System.out.println("Both are equal.");
        sc.close();
    }
}
