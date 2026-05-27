package PartOne;
import java.util.Scanner;

public class Positivty {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give a number: ");
        int value = Integer.valueOf(scanner.next());
        if (value >= 0) {
            System.out.println("positive");
        } else {
            System.out.println("negative");
        }
    }
}
