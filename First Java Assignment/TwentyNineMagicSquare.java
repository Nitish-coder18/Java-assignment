// Program TwentyNineMagicSquare: This program checks if a 3x3 matrix is a magic square.
import java.util.Scanner;

public class TwentyNineMagicSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] mat = new int[3][3];
        System.out.println("Enter 3x3 matrix:");
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                mat[i][j] = sc.nextInt();

        int sum = 0;
        for (int j = 0; j < 3; j++) sum += mat[0][j];

        boolean magic = true;
        for (int i = 0; i < 3; i++) {
            int rowSum = 0;
            for (int j = 0; j < 3; j++) rowSum += mat[i][j];
            if (rowSum != sum) magic = false;
        }

        for (int j = 0; j < 3; j++) {
            int colSum = 0;
            for (int i = 0; i < 3; i++) colSum += mat[i][j];
            if (colSum != sum) magic = false;
        }

        if (magic) System.out.println("Magic Square");
        else System.out.println("Not a Magic Square");
        sc.close();
    }
}
