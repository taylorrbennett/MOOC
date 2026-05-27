package PartOne;
import java.util.Scanner;

public class GeorgeOrwell {
    public static void main(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give number: ");
        int value = Integer.valueOf(scanner.nextLine());
        if (value == 1984) {
            System.out.println("orwell");
        }
    }
}
