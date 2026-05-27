package PartTwo;
import java.util.Scanner;

public class AverageofNumbers {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int number = 0;

        while(true) {
            System.out.println("give a number: ");
            int digit = Integer.valueOf(scanner.nextLine());

            if (digit == 0) {
                break;
            }
            else {
                sum = digit + sum;
                number = number + 1;
            }
        }
        System.out.println("average of the numbers " + (sum/number));

    }
}
