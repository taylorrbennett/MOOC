package PartOne;
import java.util.Scanner;

public class AdditionFormula {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("first number");
        int first = Integer.valueOf(scanner.nextLine());
        System.out.println("second number");
        int second = Integer.valueOf(scanner.nextLine());

        System.out.println((first) + "+" + (second) + " = " + (first + second));


    }
}
