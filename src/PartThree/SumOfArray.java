package PartThree;


public class SumOfArray {

    public static void main(String[] args) {
        int[] array = {5, 1, 3, 4, 2};
        System.out.println(sumOfNumbersInArray(array));
    }

    public static int sumOfNumbersInArray(int[] array) {

        int index = 0;
        int sum = 0;
        while (index < array.length) {
            int insideNumbers = array[index];
            sum = insideNumbers + sum;
            index++;
        }
        return sum;

    }
}
