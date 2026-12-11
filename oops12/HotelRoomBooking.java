import java.util.Scanner;

class Room {
    int roomNumber;
    String roomType;
    double dailyRate;
    boolean available;

    public Room(int roomNumber, String roomType, double dailyRate) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.dailyRate = dailyRate;
        this.available = true;
    }
    
    public double bookRoom(int days) {
        if (!available) {
            System.out.println("Room is not available.");
            return 0.0;
        }
        double amount = dailyRate * days;
        available = false;
        return amount;
    }
}

public class HotelRoomBooking {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Room number: ");
        int roomNumber = sc.nextInt();

        System.out.print("Room type: ");
        String roomType = sc.next();

        System.out.print("Daily rate: ");
        double dailyRate = sc.nextDouble();

        Room room = new Room(roomNumber, roomType, dailyRate);

        System.out.print("Stay days: ");
        int days = sc.nextInt();

        double totalAmount = room.bookRoom(days);

        System.out.println();
        System.out.println("BOOKING DETAILS");
        System.out.println("Room: " + room.roomNumber + " - " + room.roomType);
        System.out.println("Days: " + days);
        System.out.printf("Total Amount: Rs. %.2f%n", totalAmount);
        System.out.println("Status: " + (room.available ? "Available" : "Booked"));

        sc.close();
    }
}


