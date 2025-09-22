// Program SixteenMatrix: This program performs operations on a 3x3 matrix -
// (A) Sum of each row (B) Sum of each column (C) Sum of main diagonal
// (D) Sum of secondary diagonal (E) Transpose
import java.util.Scanner;

public class SixteenMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] mat = new int[3][3];

        System.out.println("Enter 3x3 matrix elements:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        // Row sum
        for (int i = 0; i < 3; i++) {
            int sumRow = 0;
            for (int j = 0; j < 3; j++) sumRow += mat[i][j];
            System.out.println("Sum of Row " + (i + 1) + ": " + sumRow);
        }

        // Column sum
        for (int j = 0; j < 3; j++) {
            int sumCol = 0;
            for (int i = 0; i < 3; i++) sumCol += mat[i][j];
            System.out.println("Sum of Column " + (j + 1) + ": " + sumCol);
        }

        // Diagonals
        int mainDiag = 0, secDiag = 0;
        for (int i = 0; i < 3; i++) {
            mainDiag += mat[i][i];
            secDiag += mat[i][2 - i];
        }
        System.out.println("Sum of Main Diagonal: " + mainDiag);
        System.out.println("Sum of Secondary Diagonal: " + secDiag);

        // Transpose
        System.out.println("Transpose Matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(mat[j][i] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
