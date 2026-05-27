package PartThree;

import java.util.ArrayList;
import java.util.Scanner;

public class IndexOf {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        // Part 1: Filling the list
        while (true) {
            int input = Integer.valueOf(scanner.nextLine());
            if (input == -1) {
                break;
            }

            list.add(input);
        }

        System.out.println("");

        // Part 2: Ask for the search term
        System.out.print("Search for? ");
        int search = Integer.valueOf(scanner.nextLine());

        int index = list.get(0); // count

        int i = 0; // call an int

        while (i < list.size()) { //// o is less than the size of the list- yes; //
            int valueInside = list.get(i);

            if (search == valueInside) {
                System.out.println(i);
            }
            i++;
        }

        // TODO: Create a loop to go through the list.
        // Inside the loop, check if the value at the current index
        // matches the 'search' variable.
        // If it matches, print the index!
    }
}