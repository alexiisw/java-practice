package workbook2.exercises.theatreReservations;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner theaterTickets = new Scanner(System.in);
        System.out.println("Please enter your full name: ");
        String fullName = theaterTickets.nextLine();
        String[] splitName = fullName.split(" ");
        String firstName = splitName[0];
        firstName = firstName.substring(0,1).toUpperCase() + firstName.substring(1);

        String lastName = (splitName[splitName.length - 1]); // this will always pull the last name entered, no matter how many names are inputted
        // length is the # items in the array(list) and -1 is because index position is always one less
        lastName = lastName.substring(0,1).toUpperCase() + lastName.substring(1);

        System.out.println("Please enter the prospective date of your reservation: (MM/dd/yyyy) ");
        String reservation = theaterTickets.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy"); // tells java how to read the date that was inputted
        LocalDate reservationDate = LocalDate.parse(reservation,formatter); // this formats the inputted date to a calendar date for java to be able to read

        System.out.println("Please enter the number of tickets you would like to purchase: ");
        String ticket = theaterTickets.nextLine();
        int ticketNum = Integer.parseInt(ticket);

        System.out.printf("%d ticket(s) reserved for %tD under %s, %s.%n", ticketNum, reservationDate, lastName, firstName); // added %n to add line
        System.out.printf("%d ticket(s) reserved for %s under %s, %s.", ticketNum, reservation, lastName, firstName); // in case you wanted all 4 characters in yyyy
    }
}


