

import java.util.Scanner;

public class ElectricityConsumptionEstimator {

    // Hostel Room
    public static double calculateBill(int units) {
        return units * 6;
    }

    // Laboratory
    public static double calculateBill(int units, double equipmentCharge) {
        return (units * 6) + equipmentCharge;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        System.out.println("1. Hostel Room");
        System.out.println("2. Laboratory");

        System.out.print("Enter Consumer Type: ");
        choice = sc.nextInt();

        switch (choice) {
            case 1:
                {
                    System.out.print("Enter Units: ");
                    int units = sc.nextInt();
                    double bill = calculateBill(units);
                    System.out.println("\nELECTRICITY ESTIMATE");
                    System.out.println("Type: Hostel Room");
                    System.out.printf("Energy Charge: Rs. %.2f\n", bill);
                    System.out.printf("Total Cost: Rs. %.2f\n", bill);
                    break;
                }
            case 2:
                {
                    System.out.print("Enter Units: ");
                    int units = sc.nextInt();
                    System.out.print("Enter Equipment Charge: ");
                    double equipmentCharge = sc.nextDouble();
                    double energyCharge = units * 6;
                    double total = calculateBill(units, equipmentCharge);
                    System.out.println("\nELECTRICITY ESTIMATE");
                    System.out.println("Type: Laboratory");
                    System.out.printf("Energy Charge: Rs. %.2f\n", energyCharge);
                    System.out.printf("Equipment Charge: Rs. %.2f\n", equipmentCharge);
                    System.out.printf("Total Cost: Rs. %.2f\n", total);
                    break;
                }
            default:
                System.out.println("Invalid Consumer Type.");
                break;
        }

        sc.close();
    }
}