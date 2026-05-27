package PartTwo;
import java.util.Scanner;

public class SquareRootOfSum {
    public static void main(){
        Scanner reader = new Scanner(System.in);
        System.out.println("type a number: ");
        double number = Double.valueOf(reader.nextLine());
        Double squareRoot = Math.sqrt(number);
        System.out.println(squareRoot);
    }
}
