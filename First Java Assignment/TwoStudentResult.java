import java.util.Scanner;

public class TwoStudentResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input marks of 3 subjects
        System.out.print("Enter marks of Subject 1: ");
        int sub1 = sc.nextInt();
        
        System.out.print("Enter marks of Subject 2: ");
        int sub2 = sc.nextInt();
        
        System.out.print("Enter marks of Subject 3: ");
        int sub3 = sc.nextInt();

        // Calculate total
        int total = sub1 + sub2 + sub3;

        // Assuming each subject is out of 100
        double percentage = (total / 300.0) * 100;

        // Find grade
        char grade;
        if (percentage >= 80) {
            grade = 'A';
        } else if (percentage >= 60) {
            grade = 'B';
        } else if (percentage >= 40) {
            grade = 'C';
        } else {
            grade = 'D';
        }

        // Output result
        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + percentage + "%");
        System.out.println("Grade = " + grade);

        sc.close();
    }
}
