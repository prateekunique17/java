
import java.util.Scanner;

class CartItem {
    String product;
    double price;
    int count;

    public CartItem(String product, double price, int count) {
        this.product = product;
        this.price = price;
        this.count = count;
    }

    // Updates the quantity and returns the current object for method chaining
    public CartItem updateQuantity(int newCount) {
        this.count = newCount;
        return this;
    }

    public double calculateAmount() {
        return this.price * this.count;
    }

    public void displayItem() {
        System.out.println("CART ITEM");
        System.out.println("Item: " + this.product);
        System.out.printf("Unit Price: Rs. %.2f%n", this.price);
        System.out.println("Updated Quantity: " + this.count);
        System.out.printf("Current Total: Rs. %.2f%n", calculateAmount());
    }
}

public class ShoppingCartItemUpdate {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Item: ");
        String product = input.nextLine().trim();

        System.out.print("Unit price: ");
        double price = input.nextDouble();

        System.out.print("Initial quantity: ");
        int oldCount = input.nextInt();

        System.out.print("Updated quantity: ");
        int newCount = input.nextInt();

        CartItem cart = new CartItem(product, price, oldCount);
        cart.updateQuantity(newCount);

        System.out.println();
        cart.displayItem();

        input.close();
    }
}