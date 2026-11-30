package workbook1.exercises.mathApplication;

public class MathApp {
    public static void main(String[] args) {

        // Write code to find answers to the questions on the following page

        //Number 1 :  Find and display the highest of two variables bobSalary and garySalaryPrice
        // Set the variables to any value you want.
        double bobSalary = 58000; // a variable to represent Bob's salary
        double garySalary = 61000;  // a variable to represent Gary's salary
        double highestSalary = Math.max(bobSalary, garySalary); // a variable to represent who has the highest salary; Math.max finds the highest value

        System.out.println("The highest salary is $" + highestSalary); // displays the message and results

        // Number 2 :  Find and display the smallest of two variables named carPrice and truckPrice
        // Set the variables to any value you want.
        double carPrice = 9999.99; // variable for car price
        double truckPrice = 11995.99; // variable for truck price
        double lowestVehicleValue = Math.min(carPrice, truckPrice);// Finds the smallest of two variables

        System.out.println("The cheapest price for a vehicle is $" + lowestVehicleValue); // displays the message and results

        // Number 3: Find and display the area of a circle whose radius is 7.25
        double radius = 7.25; // given variable
        double area = Math.PI * radius * radius ; // Multiplies the radius twice and then multiplies that to PI to find the area of a circle
        // double area = Math.PI * Math.pow(radius, 2) ; this math method creates an exponent and the '2' is what you are raising 'to the power of'
        //  [multiplies radius squared (to the 2nd power) by PI to get the area of a circle

        System.out.println("The area of a circle whose radius is 7.25 is " + area); // displays the message and results

        // Number 4: Find and display the square root of a variable after it is set to 5.0
        double number = 5.0; // given variable
        double squareRoot = Math.sqrt(number); // this will find the square root of the given variable

        System.out.println("The square root of this number is " + squareRoot); // this will display the square root of the given number

        // Number 5: Find and display the distance between the points (5, 10) and (85, 50)
        // distance formula ; distance = SQRT((x1 - x2)^2 + y1 - y2)^2); add the differences and then square the results
        int x1 = 5;
        int y1 = 10;
        int x2 = 85;
        int y2 = 50;
        double distance1 = x1 - x2;
        double distance2 = y1 - y2;
        double totalDistance = Math.sqrt(Math.pow(distance1, 2) + Math.pow(distance2, 2));

        //Quicker way below - my preferred method:
        // double distance = Math.sqrt(Math.pow(85 - 5, 2) + Math.pow(50 - 10, 2)); // gets squares of each set of given points, adds them together, and gets the square root of the sum

        System.out.println("The total distance between the given points is " + totalDistance); // displays message and results



        // Number 6: Find and display the absolute (positive) value of a variable after it is set to -3.8
        double variable1 = -3.8; // given variable
        double absoluteValue = Math.abs(variable1); // this will find the positive value of the given variable

        System.out.println("The absolute value of this number is " + absoluteValue); // displays the message and results

        // Number 7: Find and display a random number between 0 and 1
        double randomNumber = Math.random(); // this method automatically finds a random number between 0 and 1

        System.out.println("Your randomly generated number is " + randomNumber); // displays message and results

        // Number 8: Calculate how many minutes are in 24 days, use a variable for each value you calculate with.
        int days = 24 ; // given number of days
        int hoursInDay = 24 ; // states how many hours are in a day
        int minutesInHour = 60 ; // states how many minutes are in an hour
        int minutesinDay = Math.multiplyExact(hoursInDay, minutesInHour); // multiplies the two variables together to get the amount of minutes in a day
        int totalMinutes = Math.multiplyExact(minutesinDay, days); // multiplies the results from the previous line with the given amount of days

        System.out.println("There are a total of " + totalMinutes + " minutes in " + days + " days"); // displays message with results

        // BONUS: How many milliseconds?
        int millisecondInMinute = 60000;
        long totalMilliseconds = Math.multiplyExact(totalMinutes, millisecondInMinute);
        System.out.println("If you were wondering, that is " + totalMilliseconds + " milliseconds in " + days + " days"); // displays the reults in milliseconds


    }
}
