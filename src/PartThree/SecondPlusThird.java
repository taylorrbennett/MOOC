package PartThree;
import java.util.ArrayList;

public class SecondPlusThird {
    public static void main() {
        ArrayList<Integer> numberAdder = new ArrayList<>();

        numberAdder.add(1);
        numberAdder.add(2);
        numberAdder.add(3);
        numberAdder.add(4);
        numberAdder.add(0);

        System.out.println(numberAdder.get(2 + 3));
    }
}
