package PartOne;
import java.util.Scanner;

public class AncientHistory {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("give a year: ");
        int value = Integer.valueOf(scanner.nextLine());
        if (value < 2015) {
            System.out.println("Ancient History");
        }

    }
}
