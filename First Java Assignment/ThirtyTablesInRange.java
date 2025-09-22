// Program ThirtyTablesInRange: This program prints multiplication tables
// for all numbers in a given range.
import java.util.Scanner;

public class ThirtyTablesInRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter start of range: ");
        int start = sc.nextInt();
        System.out.print("Enter end of range: ");
        int end = sc.nextInt();

        for (int i = start; i <= end; i++) {
            System.out.println("Table of " + i + ":");
            for (int j = 1; j <= 10; j++) {
                System.out.println(i + " x " + j + " = " + (i * j));
            }
            System.out.println();
        }
        sc.close();
    }
}
