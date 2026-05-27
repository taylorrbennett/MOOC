package PartOne;
import java.util.Scanner;

public class GiftTax {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Value of the gift? ");
        double value = Double.valueOf(scanner.nextLine());


        if (value < 5000){
            System.out.println("no worries");}
        else if (  value >= 5000 && value <= 25000 ) {
            System.out.println("Tax: " + (100 + ( value - 5000) * .08));
        }
        else if ( value >= 25000 && value <= 55000 ) {
            System.out.println("Tax: " + (1700 + ( value - 25000) * .10));
        }
        else if (  value >= 55000 && value <= 200000 ) {
            System.out.println("Tax: " + (4700 + (value - 55000) * .12));
        }
        else if ( value >= 200000 && value <= 1000000 ) {
            System.out.println("Tax: " + (22100 + (value - 200000) * .15));
        }
        else if ( value >= 1000000) {
            System.out.println("Tax: " + (142100 + (value - 1000000) * .17));
        }

    }
}
// had to look online to fix this - used || and should have used &&