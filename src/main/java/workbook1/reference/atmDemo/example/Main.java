package workbook1.reference.atmDemo.example;

import java.util.Scanner;

import static workbook1.reference.atmDemo.Main.showMenu;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int correctPin = 6767;


        System.out.println("Welcome to Java ATM!");

        System.out.print("Enter your PIN: ");
        int pin = scanner.nextInt();

        if (pin == correctPin) {
            showMenu();
        } else {
            System.out.println("Incorrect PIN. Access denied.");
        }
    }
}

//        System.out.println("Welcome to Java ATM!");
//
//        System.out.print("Enter your PIN: ");
//    int pin = scanner.nextInt();
//
//        if (pin == correctPin) {
//        showMenu();
//    } else {
//        System.out.println("Incorrect PIN. Access denied.");
//    }

