package PartOne;
import java.util.Scanner;

public class CheckYourAge {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Tell me your age ");

        double age = Double.valueOf(scanner.nextLine());

        if (age > 0 || age > 120) {
            System.out.println("sweet");
        }
        else {
            System.out.println("nuhuh ");
        }
    }
}
