package PartThree;
import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class IsItTrue {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("give a string");
        String truth = String.valueOf(scanner.nextLine());

        if (truth.equals("true")) {
            System.out.println("You got it right ");
        }
        else {
            System.out.println("try again!");
        }

    }
}
