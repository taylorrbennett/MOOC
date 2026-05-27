package PartThree;
import java.util.Scanner;

public class Login {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Write your username");
        String Username = String.valueOf(scanner.nextLine());
        System.out.println("Write your password");
        String Password = String.valueOf(scanner.nextLine());

        if (Username.equals("alex") && (Password.equals("sunshine"))) {
            System.out.println("You have sucessfully logged in");
        }
        else if (Username.equals("emma") && (Password.equals("haskell"))) {
            System.out.println("You have sucessfully logged in");
        }
        else {
            System.out.println("no ");
        }
        }

    }

