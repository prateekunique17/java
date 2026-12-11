
import java.util.Scanner;

class Product {
    String productId;
    String name;
    double price;
    int quantity;

    // Constructor parameters share names with instance variables; "this" resolves the ambiguity
    public Product(String productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public double calculateTotalValue() {
        return this.price * this.quantity;
    }

    public void displayProduct() {
        System.out.println("PRODUCT BILL");
        System.out.println("Product: " + this.productId + " - " + this.name);
        System.out.printf("Price: Rs. %.2f%n", this.price);
        System.out.println("Quantity: " + this.quantity);
        System.out.printf("Total Value: Rs. %.2f%n", calculateTotalValue());
    }
}

public class ProductBillingWithThis {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Product ID: ");
        String productId = sc.next();

        sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        System.out.print("Quantity: ");
        int quantity = sc.nextInt();

        Product product = new Product(productId, name, price, quantity);

        System.out.println();
        product.displayProduct();

        sc.close();
    }
}