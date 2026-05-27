package PartTwo;
import java.util.ArrayList;


public class IndexOfSmallest {
    public static void main() {
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);

        int smallest = numbers.get(0);

        for (int i = 0; i < numbers.size(); i++) {
            int number = numbers.get(i);
            if (smallest < number); {
                smallest = number;
            }
        }
        System.out.println("The smallest number: " + smallest );



    }
}
