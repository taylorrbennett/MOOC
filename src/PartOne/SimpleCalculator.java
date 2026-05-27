package PartOne;
import java.util.Scanner;

public class SimpleCalculator {
    public static void main(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give the first number: ");
        double first = Double.valueOf(scanner.nextLine());
        System.out.println("Give the second number: ");
        double second = Double.valueOf(scanner.nextLine());

        System.out.println(first + " + " + second + " = " + (first + second));
        System.out.println(first + " - " + second + " = " + (first - second));
        System.out.println(first + " * " + second + " = " + (first * second));
        System.out.println(first + " / " + second + " = " + (first / second));
    }
}
