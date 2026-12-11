
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


class ParkingTicket {
    Vehicle vehicle;
    double fee;

    public ParkingTicket(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.fee = calculateFee();
    }

    // Calculates the parking fee based on vehicle type and hours parked
    private double calculateFee() {
        if (vehicle.type == 1) {
            return 5 + (vehicle.hours * 5.0);
        } else {
            return vehicle.hours * 15.0;
        }
    }

    public void printTicket(int ticketNumber) {
        System.out.printf("TICKET %d: %s, %s, %d hours, Fee Rs. %.0f%n",
                ticketNumber, vehicle.vehicleNumber, vehicle.getTypeName(), vehicle.hours, fee);
    }
}