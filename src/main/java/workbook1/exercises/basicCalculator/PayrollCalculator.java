package workbook1.exercises.basicCalculator;

import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {
        Scanner calculator = new Scanner(System.in);

        //Exercise 5 : Calculate and display the employee's name and their gross pay.

        System.out.print("Enter your name: "); // asks employees name
        String employeeName = calculator.nextLine(); // stores the variable inputted

        System.out.print("Enter your hourly pay rate: "); // asks user their hourly pay rate
        double payRate = calculator.nextDouble(); // stores the variable inputted

        System.out.print("Enter the number of hours you worked: "); // asks user hours worked in pay period
        double hoursWorked = calculator.nextDouble(); // stores the variable inputted; double in case fraction of an hour was worked
        //Bonus :  figure out how to pay 1.5x overtime after 40 hours
        if (hoursWorked > 40){
            payRate = (payRate * 40) + ((hoursWorked - 40) * (payRate * 1.5));
            // (pay rate * reg hours [40]) ; multiply pay rate with 40 (amount of reg pay hours before OT)
            // ((# of hours worked - 40) ;  this gets the OT hours
            // (pay rate * 1.5 ; this gets the OT rate
        }

        double grossPay = hoursWorked * payRate; // multiplies users pay rate with how many hours was worked in the pay period
//        System.out.print("I have your name as " + employeeName + ", and your gross pay for this weeks pay period is: $" + grossPay);
        // pulls the stored user inputs and displays the result within the message

        System.out.print("I have your name as " + employeeName + ", and your gross pay for this weeks pay period is: $" + grossPay);
        // pulls the stored user inputs and displays the result within the message
    }
}
