
import java.util.Scanner;

public class StudentAcademicProfile {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of students: ");
        int n = sc.nextInt();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Student " + (i + 1) + " Roll Number: ");
            int roll = sc.nextInt();
            System.out.print("Student " + (i + 1) + " Name: ");
            String name = sc.next();
            System.out.print("Student " + (i + 1) + " Marks: ");
            double marks = sc.nextDouble();
            System.out.print("Student " + (i + 1) + " Attendance: ");
            double attendance = sc.nextDouble();

            students[i] = new Student();
            students[i].assignData(roll, name, marks, attendance);
            students[i].calculateResult();
        }

        System.out.println();
        System.out.println("STUDENT PROFILES");
        for (int i = 0; i < n; i++) {
            students[i].displayProfile();
        }

        sc.close();
    }
}