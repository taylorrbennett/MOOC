package PartOne;
import java.util.Scanner;

public class CreateAStory {

    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.println("What is your characters name?");
        String name = reader.nextLine();

        System.out.println("What is your character profession");
        String job = reader.nextLine();

        System.out.println("Here is the story: Once upon a time there was " + name + " who was a " + job +". On the way to work, " + name + " reflected on life. " + "Perhaps " + name + " will not be a "  + job + " forever.");
    }

}
