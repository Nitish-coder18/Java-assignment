// Program EighteenCommandLineSumLargest: This program takes numbers
// as command line arguments and prints their sum and largest number.
public class EighteenCommandLineSumLargest {
    public static void main(String[] args) {
        int sum = 0;
        int max = Integer.MIN_VALUE;

        for (String arg : args) {
            int num = Integer.parseInt(arg);
            sum += num;
            if (num > max) max = num;
        }

        System.out.println("Sum = " + sum);
        System.out.println("Largest = " + max);
    }
}
