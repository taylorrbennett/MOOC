package PartTwo;
import java.util.Scanner;

public class OnlyPositivies {
    public static void main(){
        Scanner reader = new Scanner(System.in);

        while(true) {
            System.out.println("Give a number ");
            int number = Integer.valueOf(reader.nextLine());

            if (number > 0) {
                number = number * number;
                System.out.println(number);
            }
            if (number == 0){
                break;
            }
            if (number < 0) {
                System.out.println("Unsuitable number");
            }
            if (number < 0) {
                continue;
            }
        }


    }
}
