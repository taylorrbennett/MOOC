package PartThree;

import java.util.Scanner;
import java.util.ArrayList;

public class RememberTheseNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        while (true) {
            int luku = Integer.valueOf(scanner.nextLine());
            if (luku == -1) {
                break;
            }
            numbers.add(luku);
        }
        int huh = 0;
        while (huh < numbers.size()) {
            System.out.println(numbers.get(huh));
            huh++;

            // TODO: Use a loop to print all numbers in the list
        }
    }
}