
import java.util.Scanner;

public class AssessmentSummary {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        final int TOTAL_STUDENTS = 5;
        final int TOTAL_TESTS = 3;

        int[][] scores = new int[TOTAL_STUDENTS][TOTAL_TESTS];

        System.out.println("Marks for 5 students, 3 assessments each:");

        for (int row = 0; row < TOTAL_STUDENTS; row++) {
            System.out.print("Student " + (row + 1) + ": ");
            for (int col = 0; col < TOTAL_TESTS; col++) {
                scores[row][col] = input.nextInt();
            }
        }

        System.out.println();

        for (int row = 0; row < TOTAL_STUDENTS; row++) {

            int sum = 0;

            for (int col = 0; col < TOTAL_TESTS; col++) {
                sum += scores[row][col];
            }

            double avg = (double) sum / TOTAL_TESTS;

            System.out.printf("Student %d: Total %d, Average %.2f%n",
                    (row + 1), sum, avg);
        }

        input.close();
    }
}