import java.util.Scanner;

public class hello {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.print("Enter First Number:");
        int Number1 = Sc.nextInt();
        System.out.print("Enter Second Number:");
        int Number2 = Sc.nextInt();
        int Number3= Number1 + Number2;
        System.out.print("The sum of the given Number is:" + Number3);
    }
}