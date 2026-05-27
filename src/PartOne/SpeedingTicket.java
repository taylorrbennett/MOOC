package PartOne;
import java.util.Scanner;

public class SpeedingTicket {
    public static void main(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give speed: ");
        int value = Integer.valueOf(scanner.nextLine());
        if (value > 120) { // code block
            System.out.println("speeding ticket");
        }
    }
}
// code block define program structure and its bounds - also tab key when indenting for code blocks