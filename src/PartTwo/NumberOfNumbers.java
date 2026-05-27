package PartTwo;
import java.util.Scanner;

public class NumberOfNumbers {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        int total = 0;

        while(true) {
            System.out.println("give a number?");
            int number = Integer.valueOf(scanner.nextLine());

            if (number == 0) {
                break;
            }
            else {
                total = total + 1;
            }
        }
        System.out.println("Number of numbers: " + total);
    }
}
