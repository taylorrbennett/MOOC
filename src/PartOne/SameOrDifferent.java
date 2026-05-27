package PartOne;
import java.util.Scanner;

public class SameOrDifferent {
    public static void main(){
        Scanner reader = new Scanner(System.in);
        System.out.println("Write a string ");
        String first = reader.nextLine();
        String second = reader.nextLine();

        if (first.equals(second)) {
            System.out.println("same");
        }
        else {
            System.out.println("different");
        }
    }

}
