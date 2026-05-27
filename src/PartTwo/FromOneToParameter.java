package PartTwo;
import java.util.Scanner;

public class FromOneToParameter {
    public static void main() {
        printUntilNumber(5);
    }
    public static void printUntilNumber(int number) {
        int i = 0;
        while (number >= i) {
            System.out.println(i);
            i++;
        }
    }
}
