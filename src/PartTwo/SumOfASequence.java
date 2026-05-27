package PartTwo;
import java.util.Scanner;

public class SumOfASequence {
    public static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Last number?");

        int last = Integer.valueOf(scanner.nextLine());
        int start = 0;

        int i =0;
        while (i <= last) {
            start = start + i;
            i++;
        }
        System.out.println(start);
    }
}
