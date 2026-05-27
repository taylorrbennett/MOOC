package PartTwo;
import java.util.Scanner;

public class Reprint {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        int number = Integer.valueOf(scanner.nextLine());
        int i = 0;
        while (i < number) {
            printText();
            i++;
        }

    }
    public static void printText(){
        System.out.println("In a hole in the ground there lived a method");
    }
}
