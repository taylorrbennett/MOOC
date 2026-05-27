package PartTwo;
import java.sql.SQLOutput;
import java.util.Scanner;

public class AbsoluteValue {
    public static void main() {
        Scanner reader = new Scanner(System.in);
        System.out.println("give me a number: (irish accent)");
        double value = Double.valueOf(reader.nextLine());

        if (value >= 0 ) {
            System.out.println(value);
        } else if(value < 0) {
            System.out.println(value * -1);
        } else {
            System.out.println("HAD A BAD DAY SING A SAD SONG");
        }

    }
}
