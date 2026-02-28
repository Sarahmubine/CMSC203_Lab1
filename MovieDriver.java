import java.util.Scanner;

public class MovieDriver {

public static void main(String[] args) {

Scanner keyboard = new Scanner(System.in);
String continueChoice = "yes";

while (continueChoice.equalsIgnoreCase("yes")) {

System.out.println("Enter the movie title:");
String title = keyboard.nextLine();

System.out.println("Enter the movie rating:");
String rating = keyboard.nextLine();

System.out.println("Enter the number of tickets sold:");
int soldTickets = keyboard.nextInt();
keyboard.nextLine(); // clear buffer

Movie movie = new Movie(title, rating, soldTickets);

System.out.println(movie.toString());

System.out.println("Do you want to enter another movie? (yes/no)");
continueChoice = keyboard.nextLine();
}

System.out.println("Program finished.");
}
}
