
import java.util.Scanner;

public class HostelElectricityMatrix {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int ROOMS = 4;
        final int DAYS = 7;
        int[][] units = new int[ROOMS][DAYS];

        System.out.println("Units for 4 rooms over 7 days:");
        for (int i = 0; i < ROOMS; i++) {
            System.out.print("Room " + (i + 1) + ": ");
            for (int j = 0; j < DAYS; j++) {
                units[i][j] = sc.nextInt();
            }
        }

        int hostelTotal = 0;
        int[] roomTotals = new int[ROOMS];

        for (int i = 0; i < ROOMS; i++) {
            int roomSum = 0;
            for (int j = 0; j < DAYS; j++) {
                roomSum += units[i][j];
            }
            roomTotals[i] = roomSum;
            hostelTotal += roomSum;
        }

        System.out.println();
        for (int i = 0; i < ROOMS; i++) {
            System.out.println("Room " + (i + 1) + " Weekly Units: " + roomTotals[i]);
        }
        System.out.println("Total Hostel Consumption: " + hostelTotal + " units");

        sc.close();
    }
}