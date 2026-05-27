package PartTwo;
import java.util.Scanner;

public class SumOfASequencePartTwo {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("First number?");
        int first = Integer.valueOf(scanner.nextLine());
        System.out.println("Last number?");
        int last =Integer.valueOf(scanner.nextLine());

        int result = 0;
        for (int i = first; i <= last; i++) {
            result += i;
        }
        System.out.println(result);
    }
}
