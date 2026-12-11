
import java.util.Scanner;

public class EmployeeSalarySlip {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter Basic Salary: ");
        double amount = scan.nextDouble();

        double rent = amount * 20 / 100;
        double bonus = amount * 10 / 100;
        double fund = amount * 12 / 100;

        double total = amount + rent + bonus;
        double payable = total - fund;

        System.out.println("\nSALARY SLIP");

        System.out.printf("Basic Salary: Rs. %.2f\n", amount);
        System.out.printf("HRA (20%%): Rs. %.2f\n", rent);
        System.out.printf("DA (10%%): Rs. %.2f\n", bonus);
        System.out.printf("PF (12%%): Rs. %.2f\n", fund);
        System.out.printf("Gross Salary: Rs. %.2f\n", total);
        System.out.printf("Net Salary: Rs. %.2f\n", payable);

        scan.close();
    }
}