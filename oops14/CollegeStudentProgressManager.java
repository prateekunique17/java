
import java.util.Scanner;



public class CollegeStudentProgressManager {

    static final int SUBJECTS = 5;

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

            int[] marks = new int[SUBJECTS];
            System.out.print("Student " + (i + 1) + " Marks (" + SUBJECTS + "): ");
            for (int j = 0; j < SUBJECTS; j++) {
                marks[j] = sc.nextInt();
            }

            System.out.print("Student " + (i + 1) + " Attendance: ");
            int attendance = sc.nextInt();

            students[i] = new Student(roll, name, marks, attendance);
        }

        System.out.println();
        System.out.println("CLASS REPORT");
        for (Student s : students) {
            s.displayReport();
        }

        sc.close();
    }
}