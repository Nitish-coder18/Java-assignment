/**
 * 1
 * 1 2
 * 1 2 3
 * 1 2 3 4
 */

public class ThirteenPattern5 {
    public static void main(String[] args) {

        int totalRows = 4;

        System.out.println("Generating the number pattern:");

        for (int i = 1; i <= totalRows; i++) {

            for (int j = 1; j <= i; j++) {

                System.out.print(" " + j);
            }
            System.out.println();
        }
    }
}
