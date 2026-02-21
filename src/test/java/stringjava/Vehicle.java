package stringjava;

public class Vehicle {
    String companyName;
    String color;
    String model;

    void topSpeed() {
        System.out.println("Top Speed is 200 km/h");
       
    }

    class EvVehicle extends Vehicle {
    String batteryCapacity;

    void range() {
        System.out.println("Range of vehicle is 500 km");
    }

    public static void main(String[] args) {
        EvVehicle car = new EvVehicle();
        car.topSpeed(); // Parent class method
        car.range();    // Child class method
    }
}
