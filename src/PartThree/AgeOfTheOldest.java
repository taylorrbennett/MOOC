package PartThree;
import java.util.Scanner;


public class AgeOfTheOldest {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int count = 0;
        String longestName = "";

        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;
            }

            String[] parts = input.split(",");
            int birthYear = Integer.valueOf(parts[1]);
            String name = parts[0];

            sum = sum + birthYear;
            count = count + 1;

            if (name.length() > longestName.length()) {
                longestName = name;
            }
        }

// 3. AFTER the loop, calculate and print the results
        if (count > 0) {
            System.out.println("Longest name: " + longestName);
            System.out.println("Average of the birth years: " + (1.0 * sum / count));
        }
    }}
