package PartOne;
import java.util.Scanner;

public class VariableFinalProject {
    public static void main(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Give a string");
        String words = scanner.nextLine();

        System.out.println("give an integer");
        int integer = Integer.valueOf(scanner.nextLine());

        System.out.println("give a double");
        double floatingPoint = Double.valueOf(scanner.nextLine());

        System.out.println("give a boolean");
        boolean trueOrFalse = Boolean.valueOf(scanner.nextLine());

        System.out.println("You gave the string " + words);
        System.out.println("You gave the integer " + integer);
        System.out.println("You gave the double " + floatingPoint);
        System.out.println("You gave the boolean " + trueOrFalse);

    }
}
