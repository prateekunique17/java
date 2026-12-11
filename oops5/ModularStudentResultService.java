

import java.util.Scanner;

public class ModularStudentResultService {

    public static int calculateTotal(int m1, int m2, int m3, int m4, int m5) {
        return m1 + m2 + m3 + m4 + m5;
    }

    public static double calculatePercentage(int total, int maxMarks) {
        return (double) total * 100 / maxMarks;
    }

    public static boolean isPassed(double percentage) {
        return percentage >= 40;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int m1, m2, m3, m4, m5;

        System.out.print("Enter marks of Subject 1: ");
        m1 = sc.nextInt();

        System.out.print("Enter marks of Subject 2: ");
        m2 = sc.nextInt();

        System.out.print("Enter marks of Subject 3: ");
        m3 = sc.nextInt();

        System.out.print("Enter marks of Subject 4: ");
        m4 = sc.nextInt();

        System.out.print("Enter marks of Subject 5: ");
        m5 = sc.nextInt();

        int total = calculateTotal(m1, m2, m3, m4, m5);
        double percentage = calculatePercentage(total, 500);

        System.out.println("\nSTUDENT RESULT");
        System.out.println("Total: " + total);
        System.out.printf("Percentage: %.2f%%\n", percentage);

        if (isPassed(percentage))
            System.out.println("Status: PASS");
        else
            System.out.println("Status: FAIL");

        sc.close();
    }
}

