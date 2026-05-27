package PartOne;
import java.util.Scanner;

public class AverageofTwoNumbers {
    public static void main(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("First number");
        double first = Double.valueOf(scanner.nextLine());
        System.out.println("Second number");
        double second = Double.valueOf(scanner.nextLine());

        System.out.println("The average is " + (first + second) / 2 );


    }
}
