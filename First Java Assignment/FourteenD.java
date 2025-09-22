// Program TenD: This program takes 10 numbers in an array and checks if a given number is present or not.
import java.util.Scanner;

public class FourteenD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];

        System.out.println("Enter 10 numbers:");
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter a number to search: ");
        int search = sc.nextInt();

        boolean found = false;
        for (int i = 0; i < 10; i++) {
            if (arr[i] == search) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println(search + " is present in the array.");
        } else {
            System.out.println(search + " is not present in the array.");
        }

        sc.close();
    }
}
