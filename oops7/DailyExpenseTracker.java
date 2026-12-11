
import java.util.Scanner;

public class DailyExpenseTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] expense = new double[7];

        double total = 0;

        System.out.println("Enter expenses for 7 days");

        for (int i = 0; i < 7; i++) {

            while (true) {

                System.out.print("Day " + (i + 1) + ": ");
                expense[i] = sc.nextDouble();

                if (expense[i] >= 0)
                    break;

                System.out.println("Expense cannot be negative.");
            }

            total += expense[i];
        }

        System.out.print("Enter Daily Budget Limit: ");
        double budget = sc.nextDouble();

        int overBudget = 0;

        for (int i = 0; i < 7; i++) {
            if (expense[i] > budget)
                overBudget++;
        }

        double average = total / 7;

        System.out.println("\nDAILY EXPENSE REPORT");

        for (int i = 0; i < 7; i++) {
            System.out.printf("Day %d : Rs. %.2f\n", (i + 1), expense[i]);
        }

        System.out.printf("Total Spending      : Rs. %.2f\n", total);
        System.out.printf("Average Spending    : Rs. %.2f\n", average);
        System.out.println("Over Budget Days    : " + overBudget);

        sc.close();
    }
}
