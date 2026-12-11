
import java.util.Scanner;

public class OnlineOrderBillCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double price, delivery, discount;
        int quantity;

        System.out.print("Enter Item Price: ");
        price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        quantity = sc.nextInt();

        System.out.print("Enter Delivery Charge: ");
        delivery = sc.nextDouble();

        System.out.print("Enter Discount Percentage: ");
        discount = sc.nextDouble();

        double subtotal = price * quantity;
        double discountAmount = subtotal * discount / 100;
        double finalAmount = subtotal - discountAmount + delivery;

        System.out.println("\nORDER BILL");

        System.out.printf("Subtotal: Rs. %.2f\n", subtotal);
        System.out.printf("Discount: Rs. %.2f\n", discountAmount);
        System.out.printf("Delivery Charge: Rs. %.2f\n", delivery);
        System.out.printf("Final Payable Amount: Rs. %.2f\n", finalAmount);

        sc.close();
    }
}
