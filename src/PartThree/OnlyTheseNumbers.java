package PartThree;

import java.util.ArrayList;
import java.util.Scanner;

public class OnlyTheseNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        // Part 1: Fill the list
        while (true) {
            int number = Integer.valueOf(scanner.nextLine());
            if (number == -1) {
                break;
            }
            numbers.add(number);
        }
        // Part 2: Get the range from the user
        System.out.print("From where? ");
        int start = Integer.valueOf(scanner.nextLine());
        System.out.print("To where? ");
        int end = Integer.valueOf(scanner.nextLine());

        int i = start;
        int t = end;
        while (i <= t ) {
            System.out.println(numbers.get(i));
            i++;
        }



        // TODO: Create a loop that starts at the 'start' index
        // and keeps going until it reaches the 'end' index.
        // Inside the loop, use numbers.get(...) to print the values.

    }
}