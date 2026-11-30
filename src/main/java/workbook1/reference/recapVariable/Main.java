package workbook1.reference.recapVariable;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {


        /** Java Mini Challenge: My Movie & Streaming Profile 🍿
         Let's get to know each other through movies and series!
         Create a Java program that stores and displays information about your movie and streaming preferences.
         Your program should include:
         🎥 Your favorite movie title
         🎭 Your favorite movie genre
         📅 The release year of your favorite movie
         ⏱️ The movie duration in minutes
         🍿 How many times you've watched that movie
         📺 Your favorite streaming platform (Netflix, Disney+, etc.)
         🕒 How many hours per week you spend watching movies or series
         ⭐ Your movie rating (1–10)
         Requirements:
         Create variables to store your answers.
         Choose the correct Java data types.
         Use System.out.println() to display your information.
         Make your console output easy and fun to read.
         Bonus Challenge ⭐
         Calculate how many hours you spend watching movies or series in a month.
         Add one interesting fact about your movie preferences.
         Display everything as a personal movie profile.
         */
//
//        System.out.println("Hello my name is Alexis and this is little bit about me:");
//
//        String movieTitle = "The Wood";
//        String movieGenre = "Horror movies";
//        int movieReleased = 1996;
//        int durationOfMovie = 106;
//        int repeatedWatch = 300;
//        String streamingPlatform = "Disney +";
//        int hoursWatchingTv = 10;
//        int movieRating = 11;
//        int hoursWatchTVMonth = (hoursWatchingTv * 4);
//        String moviePreferenceFact = "Horror movies are funny to me sometimes";
//
//        System.out.println("My favorite movie is " + movieTitle);
//        System.out.println("My favorite movie genre is " + movieGenre);
//        System.out.println("My favorite movie was made in " + movieReleased);
//        System.out.println("My favorite movie is " + (durationOfMovie) + "minutes long");
//        System.out.println("I've watched this movie atleast " + (repeatedWatch) + "in one year when I was younger");
//        System.out.println("One of my favorite streaming services is " + streamingPlatform + ", because it has a lot of my childhood shows on there");
//        System.out.println("I don't watch too much tv so I'd say about " + (hoursWatchingTv) + "hours a week");
//        System.out.println("I give my favorite movie an " + (movieRating) + ", on a scale of 1-10");
//        System.out.println("I'd probably say I watch TV about " + (hoursWatchTVMonth) + "hours a month");
//        System.out.println(moviePreferenceFact);
//
//        // creates list
//        ArrayList<String> movies = new ArrayList<>();
//        movies.add("Avatar");
//        movies.add("Titanic");
//        movies.add("The Accountant");
//        movies.add("The Housemaid");
//        System.out.println(movies);
//
        /**   float tax = subtotal * 0.0825f;
         float totalDue = subtotal + tax;
         System.out.println("Total due is: " + String.format("%.2f",  totalDue));
         # Another way is to use the printf(%.2f) method instead of print() or println(); excepts format strings as well
         Example1:  System.out.printf("Total due is: %.2f",  totalDue); // the 2 states how ,many decimals to show
         Example2:  System.out.printf(%5.2f, 2.1423453) - means it will show 5 decimal places but round to nearest hundredth place (result = 2.14000)
         */

//        int id = 10135;
//        String name = "Brandon Plyers";
//        float pay = 5239.77f;
//        System.out.printf("%s (id: %d) $%.2f", name, id, pay); // % holds the place, tells computer not to touch it;
//                                                            // identifier for placeholder always has to go second
//           Specifier       Used For        Example Output
//              %d          int (decimal)        25 (Whole numbers)
//              %x          hexadecimal          ff (lowercase) {(first # in variable) * 16 + (second # in variable) *1}
//              %X          hexadecimal          FF (uppercase) {(first # in variable) * 16 + (second # in variable) *1}
//              %f          double or float      15.75 (decimal)


//        // Favorite movie; how may hours a day do you watch movies
//        Scanner read = new Scanner(System.in);
//        System.out.print("What is your name? ");
//        String name = read.nextLine();
//        System.out.println("I read the name " + name);
//        System.out.println("What is your age?");
//        int age = read.nextInt();
//
//        System.out.print ("What is your favorite movie? ");
//        String movie = read.nextLine();
//        System.out.println("I understood your favorite movie is " + movie);

        // Create a Scanner
//        import java.util.Arrays;
//        import java.util.Scanner;     // import the Scanner class
//        import java.util.*;
//
        Scanner read = new Scanner(System.in);

        // Ask the user for name and age
        System.out.print("What is your name? "); // question the user is being asked
        String name = read.nextLine(); // instructing the computer what to dow with the inputted information
        System.out.println("Hello " + name); // displays response immediately after question is inputted

        System.out.print("How old are you? "); // question the user is being asked
        int age = read.nextInt(); // instructing the computer what to dow with the inputted information
        System.out.println("I understand you are " + age + " years old"); // displays response immediately after question is inputted

        read.nextLine(); // Clears the leftover CRLF (empty space) when going from an int to a str

        // Ask user for favorite movie and how many hours of TV they watch in a day
        System.out.print("What is your favorite movie? "); // question the user is being asked
        String favoriteMovie = read.nextLine(); // instructing the computer what to dow with the inputted information
        System.out.println("I see your favorite movie is " + favoriteMovie); // displays response immediately after question is inputted

        System.out.println("How many hours per day do you spend watching TV? "); // question the user is being asked
        int hoursPerDay = read.nextInt(); // instructing the computer what to dow with the inputted information
        System.out.println("You spend approximately " + hoursPerDay + "hours a day watching TV"); // displays response immediately after question is inputted

        //Display the results
        //you can assign all the questions at first and then have it display all the messages at the end; shown below
//        System.out.println("Hello " + name + "!");
//        System.out.println("I understand you are " + age + " years old");
//        System.out.println("I see you favorite movie is " + favoriteMovie);
//        System.out.println("You spend approximately " + hoursPerDay + " hours a day watching TV");

        // Close the Scanner
        read.close();
    }
}
