package PartTwo;
import java.util.Scanner;

public class Squared {
    public static void main() {
        Scanner reader= new Scanner(System.in);
        System.out.println("Type your number to be squared: ");
        int number = Integer.valueOf(reader.nextLine());

        int sum = number * number;

        System.out.println(sum);
    }
}
