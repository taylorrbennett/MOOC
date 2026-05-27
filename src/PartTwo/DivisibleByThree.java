package PartTwo;
import java.util.Scanner;

public class DivisibleByThree {
    public static void main() {
        divisibleByThreeInRange(2,10);
    }
    public static void divisibleByThreeInRange(int first, int second){

        while (first <= second){
            if (first % 3 == 0) {
                System.out.println(first);

            }
            first++;
        }
    }
}


