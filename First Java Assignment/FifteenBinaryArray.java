// Program BinaryArray: This program takes an integer input and prints its equivalent binary number using an array.

import java.util.Scanner;

public class FifteenBinaryArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int[] binary = new int[32]; // array to store binary digits
        int index = 0;

        // Convert to binary
        while (num > 0) {
            binary[index] = num % 2;
            num = num / 2;
            index++;
        }

        System.out.print("Binary equivalent: ");
        for (int i = index - 1; i >= 0; i--) {
            System.out.print(binary[i]);
        }

        sc.close();
    }
}
