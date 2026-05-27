package PartThree;

public class Printer {

    public static void main(String[] args) {
        int[] array = {5, 1, 3, 4, 2};
        printArrayInStars(array);
    }

    public static void printArrayInStars(int[] array) {

        for (int index = 0; index < array.length; index++) {
            int starsToPrint = array[index];
            for (int sum = 0; sum < starsToPrint; sum++) {
                System.out.print("*");
            }
            System.out.println("");

            // 3. The Inner Loop (The TODO):
            // Inside this row, you need ANOTHER loop.
            // This loop should run 'starsToPrint' times.
            // Each time it runs, it prints a single star: System.out.print("*");


            // 4. After the inner loop finishes printing all stars for the row:
            // Move to the next line: System.out.println("");
        }
    }
}