package PartTwo;
import java.util.Scanner;

public class CountingToHundred {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("ill teach you how to count, give me a number");
        int start = Integer.valueOf(scanner.nextLine());
        int end = 100;

        for(int i = start; i <= end; i++) {
            System.out.println(i);
        }
    }
}
