package PartThree;
import java.util.Scanner;


public class PrintThrice {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        String word = String.valueOf(scanner.nextLine());

        System.out.println(word + word + word);
    }
}
