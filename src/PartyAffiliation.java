import java.util.Scanner;

public class PartyAffiliation {
    public static void main(String[] args) {
        //Scanner to read what the user types
        Scanner in = new Scanner(System.in);

        String choice = "";

        // Print out the menu for the user
        System.out.println("Choose your party affiliation:");
        System.out.println("D - Democrat");
        System.out.println("R - Republican");
        System.out.println("I - Independent");
        System.out.print("Enter the first letter of your party affiliation: ");

        // Read user choice
        choice = in.nextLine();


        // Processing user input
        if (choice.equalsIgnoreCase("D")) {
            System.out.println("You get a Democratic Donkey.");
        }
        else if (choice.equalsIgnoreCase("R")) {
            System.out.println("You get a Republican Elephant.");
        }
        else if (choice.equalsIgnoreCase("I")) {
            System.out.println("You get an Independent Person.");
        }
        // Default catch-all for any other random input
        else {
            System.out.println("You get an Other.");
        }
    }
}