// Program TwentyStudent: This program creates a Student class with marks1, marks2, marks3
// and methods getData(), calculateResult(), showResult().
import java.util.Scanner;

class Student {
    int marks1, marks2, marks3;
    int total;
    double average;

    void getData(int m1, int m2, int m3) {
        marks1 = m1;
        marks2 = m2;
        marks3 = m3;
    }

    void calculateResult() {
        total = marks1 + marks2 + marks3;
        average = total / 3.0;
    }

    void showResult() {
        System.out.println("Marks: " + marks1 + ", " + marks2 + ", " + marks3);
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
    }
}

public class TwentyStudent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s = new Student();
        System.out.println("Enter 3 marks:");
        int m1 = sc.nextInt(), m2 = sc.nextInt(), m3 = sc.nextInt();
        s.getData(m1, m2, m3);
        s.calculateResult();
        s.showResult();
        sc.close();
    }
}
