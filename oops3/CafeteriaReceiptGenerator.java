
import java.util.Scanner;

public class CafeteriaReceiptGenerator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Item Name: ");
        String product = input.nextLine();

        System.out.print("Enter Unit Price: ");
        double rate = input.nextDouble();

        System.out.print("Enter Quantity: ");
        int qty = input.nextInt();

        System.out.print("Enter GST Rate (%): ");
        double taxRate = input.nextDouble();

        double amount = rate * qty;
        double tax = amount * taxRate / 100;
        double totalBill = amount + tax;

        System.out.println("\nCAFETERIA RECEIPT");
        System.out.println("---------------------------");
        System.out.println("Item: " + product);
        System.out.printf("Subtotal: Rs. %.2f\n", amount);
        System.out.printf("GST: Rs. %.2f\n", tax);
        System.out.printf("Grand Total: Rs. %.2f\n", totalBill);
        System.out.println("---------------------------");

        input.close();
    }
}