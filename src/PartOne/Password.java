package PartOne;
import java.util.Scanner;

public class Password {
    public static void main(){
        Scanner reader = new Scanner(System.in);
        System.out.println("Enter a password");
        String password = reader.nextLine();

        if (password.equals("Capcut Draconis")) {
            System.out.println("Good");
        } else {
            System.out.println("sucks");
        }


    }
}
