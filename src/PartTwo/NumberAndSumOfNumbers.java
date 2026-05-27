package PartTwo;
import java.util.Scanner;

public class NumberAndSumOfNumbers {
    public static void main(){
        Scanner scanner = new Scanner (System.in);
        int number = 0;
        int sum = 0;

        while(true) {
            System.out.println("Give a number: ");
            int bop = Integer.valueOf(scanner.nextLine());

            if (bop == 0){
                break;
            }
            else {
                number = number + 1;
                sum = sum + bop;
            }
        }
        System.out.println("number of number: " + number);
        System.out.println("Sum of numbers: " + sum);
    }
}
