package PartTwo;
import java.util.Scanner;

public class ComparingNumbers {
    public static void main() {
        Scanner reader = new Scanner(System.in);
        System.out.println("first value");
        double first = Double.valueOf(reader.nextLine());
        System.out.println("second value");
        double second = Double.valueOf(reader.nextLine());

        if (first > second) {
            System.out.println(first + " is greater than " + second);
        } else if (second > first) {
            System.out.println(second + " is greater than " + first);
        } else
            System.out.println(first + " is equal to " + second);
    }
}