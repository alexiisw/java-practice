package workbook1.reference.OOP;

public class Car {

    //CAR INFORMATION
    String brand;
    String model;
    int buildYear;
    String vin;
    String color;

    // METHOD TO DISPLAY CAR INFORMATION
    void displayInfo() {
        System.out.println("Color: " + color);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Build Year: " + buildYear);
        System.out.println("VIN: " + vin);
        System.out.println("--------------------");

//        Car.dealershipInfo():
//        static void dealershipInfo();
//        static void dealershipInfo() {
//            System.out.println("Welcome to the future of RentalCars");
//        }
//        Car.dealershipInfo();
//        c1.dealershipInfo();
    }
}
