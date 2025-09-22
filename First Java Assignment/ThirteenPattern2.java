// File: Pattern2.java
public class ThirteenPattern2 {

    public static void main(String[] args) {

        int rows = 4;
        
        System.out.println("Pattern 2:");

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }

            System.out.println();
        }
    }
}