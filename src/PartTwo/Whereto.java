package PartTwo;
import java.util.Scanner;

public class Whereto {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Where to? ");
        int start = 1;
        int end = Integer.valueOf(scanner.nextLine());

        for(int i = start; i <= end; i++) {
            System.out.println(i);
        }
    }
}
