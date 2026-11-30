package workbook1.exercises.basicCalculator;

import java.util.Scanner;

public class BasicCalculator {

    public static void main(String[] args) {
        Scanner calculator = new Scanner(System.in);

        // Exercise 4 - Multiply the two numbers and display the results and equation
        // first number: 5 ; second number: 12
        System.out.print("Enter first number: ");
        double num1 = calculator.nextInt();

        System.out.print("Enter second number: ");
        double num2 = calculator.nextInt();

        System.out.print("What calculation would like to use: Addition, Subtraction, Division, or Multiplication: ");
        char calculationMethod = calculator.next().charAt(0);

        if (calculationMethod == 'A' || calculationMethod == 'a') { // will work no matter if input is upper or lower case
            System.out.println("The sum of these numbers would equal: " + (num1 + num2));
        }
        else if (calculationMethod == 'S' || calculationMethod == 's') { // will work no matter if input is upper or lower case
            System.out.println("The difference of these numbers would equal: " + (num1 - num2));
        }
        else if (calculationMethod == 'D' || calculationMethod == 'd') { // will work no matter if input is upper or lower case
            System.out.println("The quotient of these numbers would equal: " + (num1 / num2));
        }
        else if (calculationMethod == 'M' || calculationMethod == 'm') { // will work no matter if input is upper or lower case
            System.out.println("The product of these numbers would equal: " + (num1 * num2));
        }
    }
}

