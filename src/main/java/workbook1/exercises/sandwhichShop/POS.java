package workbook1.exercises.sandwhichShop;

import java.util.Scanner;

public class POS {
    public static void main(String[] args) {
        Scanner posSystem = new Scanner(System.in);

        String sandwichType = "";
        double sandwhichPrice = 0;
        double discount = 0;
        double loadedPrice = 0;

        System.out.print("Select desired size sandwich size: Enter (1) for regular or (2) for large ");
        int sandwichSize = posSystem.nextInt();// this line is what allows for input

        posSystem.nextLine(); // eats leftover space

        if (sandwichSize == 1) {
            sandwichType = "regular";
            sandwhichPrice = 5.45; // price of a small sandwich
            System.out.print("Would you like to make your sandwich loaded: Yes or No ");
            String wantLoaded = posSystem.nextLine();//

            if (wantLoaded.equalsIgnoreCase("yes")) {
                loadedPrice = 1;
            }
        } else if (sandwichSize == 2) {
            sandwichType = "large";
            sandwhichPrice = 8.95; // price of a large sandwich
            System.out.print("Would you like to make your sandwich loaded: Yes or No ");
            String wantLoaded = posSystem.nextLine();//

            if (wantLoaded.equalsIgnoreCase("yes")) {
                loadedPrice = 1.75;
            }
        }

        System.out.print("State your age ");
        int customerAge = posSystem.nextInt();
        if (customerAge <= 17) {
            discount = .1; // price of a small sandwich
        } else if (customerAge >= 65) {
            discount = .2; // price of a large sandwich
        }

        posSystem.nextLine();

        double totalPrice = sandwhichPrice - (sandwhichPrice * discount) + loadedPrice;

        System.out.printf("Your total will be $%.2f for a %s size sandwich.", totalPrice, sandwichType);
    }
}

// prompt for exercise listed below:

//    Step 1
//    Prompt the user for the size of the sandwich (1 or 2):
//    a. 1: Regular: base price $5.45
//    b. 2: Large: base price $8.95
//    Prompt the user for their age:
//            a. Student (17 years old or younger) – receive a 10% discount
//b. Seniors (65 years old or older) – receive a 20% discount
//    c. Everyone else won't receive a discount
//    Display the cost of the sandwich to the screen
//    Step 2
//            1. Ensure all your changes are committed and pushed to GitHub
//2. Send your repository URL to your Instructor
//104
//    EXERCISE 2
//    Modify the sandwich-shop from the last exercise to allow customers to order a "loaded"
//    sandwich (double everything).
//    Step 1
//    Prompt the user for the size of the sandwich (1 or 2):
//    a. 1: Regular: base price $5.45
//    b. 2: Large: base price $8.95
//    Prompt the user if they would like the sandwich "loaded" (yes/no). If so there is an
//    additional cost for a loaded sandwich
//    a. Regular: $1.00
//    b. Large: $1.75
//    Prompt the user for their age:
//            a. Student (17 years old or younger) – receive a 10% discount
//b. Seniors (65 years old or older) – receive a 20% discount
//    Display the cost of the sandwich to the screen
//    Step 2
//            1. Ensure all your changes are committed and pushed to GitHub
//2. Send your repository URL to your Instructor


