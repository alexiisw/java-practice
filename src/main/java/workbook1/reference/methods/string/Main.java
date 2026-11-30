package workbook1.reference.methods.string;

public class Main {
    public static void main(String[] args) {

//        String message = "Java Fundamentals";
//        message = message.toUpperCase(); //
//        System.out.println(message.length()); // the amount of characters
//        message = message.trim(); // removes all the extra spaces between the words; computer counts them as a character
//        System.out.println(message.length());
//        // can combine (or clean data)
//        // String username = " layloni     ;
//         // username = username.trim().toUpperCase();
//        //output would become "LAYLONI" capitalized with no spacing
//
//
//        // change int to a string to be able to count the length; example below
//        String enteredPincode = "1234";
//        (enteredPincode.length() < 4) {
//            System.out.println("Not enough characters/numbers in the pincode");
//        }
//        }

    String name = "Will";

    int indexNumber = name.indexOf("W");
        System.out.println(indexNumber);

    //   long bankAccountNumber = 35324445359L; // normal way to code long int; make sure L is added at the end
    // 35_324_445_359L can add _ for better human readability; doesn't show when system is reading number
    // need to convert to string to do this operation
    String bankaccountnumber = "35324445359";
    String firstThreeDigits = bankaccountnumber.substring(0, 4); // will display characters in given place ; last number is ignored
        System.out.println(firstThreeDigits);
    String lastThreeDigits = bankaccountnumber.substring(7, 11); // will display characters in given place ; last number is ignored
        System.out.println(lastThreeDigits); // could just put (7) and it will pull everything behind it; first number is the starting point
    // only use for 'last' of anything, if used in first example with no parameters it would have read all the number starting at point 0

    String cloudComputingPlatform = "Microsoft Azure Fundamentals (AZ-900)";
    String codeOnly = cloudComputingPlatform.substring(30, 36);
        System.out.println(codeOnly);


//              if using index method below
//        String cloudComputingPlatform = "Microsoft Azure Fundamentals (AZ-900)";
//        int start = cloudComputingPlatform.indexOf("("); // printing out the parenthesis
//        int end = cloudComputingPlatform.indexOf(")");
//        String platformNum = cloudComputingPlatform.substring(start, end);
//        System.out.println(platformNum);

//              split method (look into it more)
//        String courseTitle = "Microsoft Azure Fundamentals (AZ-900)";
//        String courseCode = courseTitle.split("\\(")[1].replace(")", "");
//
//          String courseTitle = "Microsoft Azure Fundamentals (AZ-900)";
//          System.out.println(courseTitle.split("[()]")[1]);
//
//        System.out.println(courseCode);


    // indexOf() && substring() method
    String courseName1 = "Microsoft Azure Fundamentals (AZ-900)";
    int startCourse1 = courseName1.indexOf("(") + 1; // printing out the parenthesis
    int endCourse1 = courseName1.indexOf(")");
    String courseNum1 = courseName1.substring(startCourse1, endCourse1);
        System.out.println(courseNum1);

    String courseName2 = "Microsoft Azure Administrator (AZ-104)";
    int startCourse2 = courseName2.indexOf("(") + 1; // printing out the parenthesis
    int endCourse2 = courseName2.indexOf(")");
    String courseNum2 = courseName2.substring(startCourse2, endCourse2);
        System.out.println(courseNum2);

    //        substring() method:
    String courseFundamentals = "Microsoft Azure Fundamentals (AZ-900)";
    String codeOnlyF = courseFundamentals.substring(30, 36);
        System.out.println(codeOnlyF);

    String courseAdministrator = "Microsoft Azure Administrator (AZ-104)";
    String codeOnlyA = courseAdministrator.substring(31, 37);
        System.out.println(codeOnlyA);

//          split() method: 3 example is a condensed version - 2 steps instead of 3

    String courseTitle1 = "Microsoft Azure Fundamentals (AZ-900)";
    String[] codeNumF = courseTitle1.split("[()]"); // splits the title into 2 parts
        System.out.println(codeNumF[1]);

    String courseTitle2 = "Microsoft Azure Administrator (AZ-104)";
    String[] codeNumA = courseTitle2.split("[()]"); // splits the title into 2 parts
        System.out.println(codeNumA[1]); // the name portion would be at index 0 and the code would be at index 1

    String courseTitle3 = "Microsoft Azure Fundamentals (AZ-800)";
        System.out.println(courseTitle3.split("[()]")[1]); // combines line 2 & 3 from above; splits the title and displays the results in one step

    // Split method if pulling from different class: Look more into this

    // code inputted in separate class:
//        public class Split {
//            public static String getCourseCode(String courseTitle) {
//                int opening = courseTitle.indexOf("(") + 1;
//                int closing = courseTitle.indexOf(")");
//                courseTitle = courseTitle.substring(opening, closing);
//
//                return courseTitle;
//            }
//        }
    // code inputted in Main class to run:
//  public static void Main(String[] args) {
//
//          String title = "Microsoft Azure Developer (AZ-204)";
//          String courseCode = Split.getCourseCode(title);
//          System.out.println(courseCode);
//
//  }
//


//                   // An array is a list of values
//          String[] fighters = { "Goku", "Gohan", "Vegeta","Zurik","Ronell"};
//          int[] numbers = {2,4,5,};
//          String fighter1 = "Goku";
//          String fighter2 = "Gohan";
//          String fighter3 = "Vegeta";
//
//
//          for (int counter = 0; counter < fighters.length ; counter++) {
//              System.out.println("Count: " + counter);
//          System.out.println(fighters[counter]);
    //}

    //   String amountOfMoneyLeoCasualluallyCariesInHisPocket = "124124.53"

//        double money = Double.parseDouble (amoutOfMoneyLeoCasuallyCarriesInHisPocket);
//        double leoMoney = Double.parseDouble(amountOfMoneyLeoCasualluallyCariesInHisPocket);
//        System.out.printf("$%,.2f%n", leoMoney);

//}
    }

}

