package workbook2.exercises.addressBuilder;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner user = new Scanner(System.in);

        System.out.print("Please state your Full Name ");
        String fullName = user.nextLine();

        System.out.print("Please provide your Billing Address \n"); // it doesn't like when I use println() for some reason
        System.out.print("Street Address: ");
        String billingStreet = user.nextLine();
        System.out.print("City: ");
        String billingCity = user.nextLine();
        System.out.print("State: ");
        String billingState= user.nextLine();
        System.out.print("Zipcode: ");
        int billingZip = user.nextInt();

        user.nextLine(); // eats extra line

        StringBuilder billing = new StringBuilder(); // builds a string to hold the information
        billing.append(billingStreet).append("\n"); // adds info to the list; \n for new line; for display purposes;
        billing.append(billingCity).append(", "); // adds info to the list; adding a comma and space; for display purposes
        billing.append(billingState).append(" "); // adds info to the list; adding a space; for display purposes
        billing.append(billingZip); // adds info to the list
        // java suggested .append().append() from my original .append( + "\n") - it is an improvement

        System.out.print("Please provide your Shipping Address \n");  // it doesn't like when I use println() for some reason
        System.out.print("Street Address: ");
        String shippingStreet = user.nextLine();

        System.out.print("City: ");
        String shippingCity = user.nextLine();
        shippingCity = shippingCity.substring(0,1).toUpperCase() + shippingCity.substring(1);

        System.out.print("State: ");
        String shippingState= user.nextLine();
        shippingState = shippingState.toUpperCase();

        System.out.print("Zipcode: ");
        int shippingZip = user.nextInt();


        StringBuilder shipping = new StringBuilder(); // builds a string to hold the information
        shipping.append(shippingStreet).append("\n"); // adds info to the list ; /n for new line; for display purposes
        shipping.append(shippingCity).append(", "); // adds info to the list ; /n for new line; adding a comma and space; for display purposes
        shipping.append(shippingState).append(" "); // adds info to the list ; /n for new line; adding a space ; for display purposes
        shipping.append(shippingZip); // adds info to the list
        // java suggested .append().append() from my original .append( + "\n") - it is an improvement

        String billingInfo = billing.toString();
        String shippingInfo = shipping.toString();
        System.out.printf("%s%n%nBilling Address:%n%s%n%nShipping Address:%n%s", fullName, billingInfo, shippingInfo); // %n to add extra line(s)

    }
}
