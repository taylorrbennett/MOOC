package PartThree;

public class PrintNeatly {

    public static void main(String[] args) {
        int[] array = {5, 1, 3, 4, 2};
        printNeatly(array);
    }

    public static void printNeatly(int[] array) {
       int index = 0;

       for (index = 0; index < array.length; index++) {
           int insideNumbers = array[index];
           System.out.print(insideNumbers);
           if (index < array.length - 1) {
               System.out.print(",");
           }
           }

           }
       }



