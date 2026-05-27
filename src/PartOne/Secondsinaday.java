package PartOne;
import java.util.Scanner;

public class Secondsinaday {
    public static void main(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give me a number of days and ill give you the seconds");
        int number = Integer.valueOf(scanner.nextLine());
        int dayIntoSeconds = number * 86400;
        System.out.println(dayIntoSeconds);


    }
}
