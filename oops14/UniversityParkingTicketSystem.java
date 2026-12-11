
import java.util.Scanner;


public class UniversityParkingTicketSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of vehicles: ");
        int n = sc.nextInt();

        ParkingTicket[] tickets = new ParkingTicket[n];
        double totalRevenue = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Vehicle " + (i + 1) + " Number: ");
            String number = sc.next();

            System.out.print("Vehicle " + (i + 1) + " Type (1-Two-wheeler, 2-Car): ");
            int type = sc.nextInt();

            System.out.print("Vehicle " + (i + 1) + " Hours: ");
            int hours = sc.nextInt();

            Vehicle vehicle = new Vehicle(number, type, hours);
            tickets[i] = new ParkingTicket(vehicle);
            totalRevenue += tickets[i].fee;
        }

        System.out.println();
        for (int i = 0; i < n; i++) {
            tickets[i].printTicket(i + 1);
        }
        System.out.printf("Total Revenue: Rs. %.0f%n", totalRevenue);

        sc.close();
    }
}