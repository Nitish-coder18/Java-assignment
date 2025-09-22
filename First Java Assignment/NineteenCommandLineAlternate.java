// Program NineteenCommandLineAlternate: This program takes command line arguments
// and prints only alternate ones (0th, 2nd, 4th, etc.)
public class NineteenCommandLineAlternate {
    public static void main(String[] args) {
        System.out.println("Alternate arguments are:");
        for (int i = 0; i < args.length; i += 2) {
            System.out.print(args[i] + " ");
        }
    }
}
