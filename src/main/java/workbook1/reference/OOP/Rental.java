package workbook1.reference.OOP;

import java.time.LocalDate;

public class Rental {
    //Method to calculate the total price - look more into this
    double calculatorTotalPrice() {
        return howManyDays * pricePerDay;
    }
    // RENT INFORMATION
    int rentalID;
    String customerName;
    int howManyDays;
    double pricePerDay;
    LocalDate rentalStartDate;
    LocalDate rentalEndDate;
    String vin;

    // DISPLAY RENTAL INFORMATION
    void displayInfo() {
        System.out.println("Rental ID: " + rentalID);
        System.out.println("Customer: " + customerName);
        System.out.println("Days: " + howManyDays);
        System.out.println("Price per day: $" + pricePerDay);
        System.out.println("Start: " + rentalStartDate);
        System.out.println("End: " + rentalEndDate);
        System.out.println("Car VIN: " + vin);
        System.out.println("Total: $" + calculatorTotalPrice());
        System.out.println("-----------------------");

    }
}

