// Program SeventeenMatrixAddMul: This program performs
// (A) Addition of two 3x3 matrices (B) Multiplication of two 3x3 matrices
import java.util.Scanner;

public class SeventeenMatrixAddMul {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[3][3], b = new int[3][3], sum = new int[3][3], mul = new int[3][3];

        System.out.println("Enter first 3x3 matrix:");
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                a[i][j] = sc.nextInt();

        System.out.println("Enter second 3x3 matrix:");
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                b[i][j] = sc.nextInt();

        // Addition
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                sum[i][j] = a[i][j] + b[i][j];

        System.out.println("Addition of matrices:");
        for (int[] row : sum) {
            for (int val : row) System.out.print(val + " ");
            System.out.println();
        }

        // Multiplication
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                for (int k = 0; k < 3; k++)
                    mul[i][j] += a[i][k] * b[k][j];

        System.out.println("Multiplication of matrices:");
        for (int[] row : mul) {
            for (int val : row) System.out.print(val + " ");
            System.out.println();
        }

        sc.close();
    }
}
