import java.util.Scanner;

public class SemesterResultCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int s1, s2, s3, s4, s5;
        System.out.print("Enter marks of Subject 1: ");
        s1 = sc.nextInt();
        System.out.print("Enter marks of Subject 2: ");
        s2 = sc.nextInt();
        System.out.print("Enter marks of Subject 3: ");
        s3 = sc.nextInt();
        System.out.print("Enter marks of Subject 4: ");
        s4 = sc.nextInt();
        System.out.print("Enter marks of Subject 5: ");
        s5 = sc.nextInt();

        int total = s1 + s2 + s3 + s4 + s5;
        double percentage = total / 5.0;

        System.out.println("\nSEMESTER RESULT");
        System.out.println("Total Marks: " + total + " / 500");
        System.out.printf("Percentage: %.2f%%\n", percentage);

        if (percentage >= 40)
            System.out.println("Result: PASS");
        else
            System.out.println("Result: FAIL");

        sc.close();
    }
}