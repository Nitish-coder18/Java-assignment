// File: Pattern3.java
// 0 
// 0 1
// 0 1 1
// 0 1 1 2
// 0 1 1 2 3


public class ThirteenPattern3 {

      public static void main(String[] args) {

      int rows = 5;

        System.out.println("Pattern 3 (Fibonacci):");
        

        for (int i = 1; i <= rows; i++) {
            int a = 0, b = 1;
            for (int j = 1; j <= i; j++) {

                System.out.print(a + " ");

                int nextTerm = a + b;
                a = b;
                b = nextTerm;
            }
            
            System.out.println();
        }
    }
}