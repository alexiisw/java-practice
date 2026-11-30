package workbook2.exercises.highschoreWins;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner finalScore = new Scanner(System.in);

//        String gameResults;

        System.out.println("Please enter results in the following format: (Home:Visitor|21:9) ");
        String gameResults = finalScore.nextLine();

        String[] separateResults = gameResults.split("[:|]"); // going to split everytime it comes across one of those symbols

        String homeTeam = separateResults[0]; // would use .toUpperCase on this line instead of below if making whole word capitalized
        homeTeam = homeTeam.substring(0,1).toUpperCase() + homeTeam.substring(1); // makes the first letter capitalized then combines it with the rest of the word

        String visitorTeam = separateResults[1]; // would use .toUpperCase on this line instead of below if making whole word capitalized
        visitorTeam = visitorTeam.substring(0,1).toUpperCase() + visitorTeam.substring(1); // makes the first letter capitalized then combines it with the rest of the word

        int homeScore = Integer.parseInt(separateResults[2]);
        int visitorScore = Integer.parseInt(separateResults[3]);

        if (homeScore > visitorScore) {
            System.out.printf("Winner: %s", homeTeam);
        }else if (homeScore < visitorScore) {
            System.out.printf("Winner: %s", visitorTeam);
        } else{
            System.out.print("Winner: Tie!");
        }
    }
}
