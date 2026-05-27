package PartOne;
import java.util.Scanner;

public class LargerThanOrEqualTo {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("first number");
        int first = Integer.valueOf(scanner.nextLine());
        System.out.println("second number");
        int second = Integer.valueOf(scanner.nextLine());

        if (first > second) {
            System.out.println("Greater number is: " + first);
        } else if (second > first) {
            System.out.println("greater number is: " + second);
        } else if (second == first) {
            System.out.println("they are equal");
        } else {
            System.out.println("something else");
        }
    }
}