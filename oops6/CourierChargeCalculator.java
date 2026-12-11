
import java.util.Scanner;

public class CourierChargeCalculator {

    // Local Delivery
    public static double calculateCharge(double load) {
        return load * 40;
    }

    // Outstation Delivery
    public static double calculateCharge(double load, double kms) {
        return (load * 40) + (kms * 1.29);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int option;

        System.out.println("1. Local Delivery");
        System.out.println("2. Outstation Delivery");

        System.out.print("Enter Delivery Type: ");
        option = input.nextInt();

        if (option == 1) {

            System.out.print("Enter Weight (kg): ");
            double load = input.nextDouble();

            double totalAmount = calculateCharge(load);

            System.out.println("\nCOURIER CHARGE");
            System.out.println("Delivery: Local");
            System.out.println("Weight: " + load + " kg");
            System.out.printf("Charge: Rs. %.2f\n", totalAmount);

        } else if (option == 2) {

            System.out.print("Enter Weight (kg): ");
            double load = input.nextDouble();

            System.out.print("Enter Distance (km): ");
            double kms = input.nextDouble();

            double totalAmount = calculateCharge(load, kms);

            System.out.println("\nCOURIER CHARGE");
            System.out.println("Delivery: Outstation");
            System.out.println("Weight: " + load + " kg");
            System.out.println("Distance: " + (int) kms + " km");
            System.out.printf("Charge: Rs. %.2f\n", totalAmount);

        } else {

            System.out.println("Invalid Delivery Type.");

        }

        input.close();
    }
}