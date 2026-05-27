package PartThree;

import java.util.ArrayList;

public class Sum {

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(3);
        numbers.add(2);
        numbers.add(6);
        numbers.add(-1);

        System.out.println("The sum: " + sum(numbers));

        numbers.add(5);
        numbers.add(1);

        System.out.println("The sum: " + sum(numbers));
    }
    public static int sum(ArrayList<Integer> numbers) {

        if (numbers.size() == 0) {
            return 0;
        }
        int sum = 0;
        for (int number: numbers) {
            sum = sum + number;
        }
        return sum;
    }
}