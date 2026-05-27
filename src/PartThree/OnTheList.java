package PartThree;
import java.util.ArrayList;
import java.util.Scanner;

public class OnTheList {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();

        while (true) {
            String name = String.valueOf(scanner.nextLine());
            if (name == "") {
                break;
            }
            names.add(name);
        }
        System.out.println("Search for? ");
        String name = String.valueOf(scanner.nextLine());

        if (names.contains(name)) {
            System.out.println("name was found ");
        }
        else {
            System.out.println("was not found ");
        }
    }
}
