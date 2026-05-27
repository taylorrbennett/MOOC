package PartTwo;
import java.util.Scanner;

public class AverageOfPositiveNumbeers {
    public static void main(){
        Scanner scanner = new Scanner(System.in);
        int number = 0;
        int sum = 0;
        System.out.println("write  NUMBER");

        while(true) {
            int digit = Integer.valueOf(scanner.nextLine());

            if(digit == 0){
                break;
            }
            if (digit > 0) {
                number = number + 1;
                sum = sum + digit;
            }
            if (digit < 0 ) {
                continue;
            }
        }
        if (number == 0 ) {
            System.out.println("sorry not work ");
        }
        else {
            System.out.println( sum/number );
        }
        }

    }

