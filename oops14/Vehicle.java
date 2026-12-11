
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


class Vehicle {
    String vehicleNumber;
    int type; // 1 = Two-wheeler, 2 = Car
    int hours;

    public Vehicle(String vehicleNumber, int type, int hours) {
        this.vehicleNumber = vehicleNumber;
        this.type = type;
        this.hours = hours;
    }

    public String getTypeName() {
        return type == 1 ? "Two-wheeler" : "Car";
    }
}


