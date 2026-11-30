package firstProject;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Welcome to the world of programming!");
        System.out.println("My name is Alexis Williams");
        System.out.println("My age is 30 years old");

        Movie myMovie = new Movie();
        myMovie.title = "You, Me & Tuscany";
        System.out.print("My favorite movie right now is " + myMovie.title);

    }
}

