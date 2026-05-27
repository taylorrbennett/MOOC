package PartTwo;
import java.util.Scanner;

public class WhereFrom {
    public static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Where to?");
        int end = Integer.valueOf(scanner.nextLine());
        System.out.println("Where from?");
        int start = Integer.valueOf(scanner.nextLine());

        for(int i = start; i <= end; i++) {
            if(end < start) {
                break;
            }
            else {
                System.out.println(i);
            }
        }

        }

}
