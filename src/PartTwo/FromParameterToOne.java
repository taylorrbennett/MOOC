package PartTwo;
import java.util.Scanner;

public class FromParameterToOne {
    public static void main() {
        printFromNumberToOne(5);
    }
    public static void printFromNumberToOne(int number){
        int i = 1;
        System.out.println(number);
        while( number > i) {
            System.out.println(number - 1);
            number--;
        }
    }
}
