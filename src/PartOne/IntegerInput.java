package PartOne;
import java.util.Scanner;

public class IntegerInput {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println(" Give a number ");
        double value = Double.valueOf(scanner.nextLine());
        System.out.println("You wrote " + value);
// Integer.valueOf = command converts string to int and Double.valueOf = converts to floating point
    }
}
