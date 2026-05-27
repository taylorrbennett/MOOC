package PartOne;
import java.util.Scanner;

public class SumOfThreeNumbers{
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("number");
        int first = Integer.valueOf(scanner.nextLine());
        System.out.println("second number ");
        int second = Integer.valueOf(scanner.nextLine());
        System.out.println("third number");
        int third = Integer.valueOf(scanner.nextLine());

        System.out.println("The sum of the number is " + (first + second + third));

    }
}

