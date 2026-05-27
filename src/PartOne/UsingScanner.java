package PartOne;
import java.util.Scanner;

public class UsingScanner {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in); // create a tool for reading user input and name it scanner

        System.out.println("Write a message: "); // telling the user to write something

        String message = scanner.nextLine(); // "String message = (string that was given as input)"

        System.out.println(message); // prints the message written by the user
    }
}
