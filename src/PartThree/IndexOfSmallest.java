package PartThree;

import java.util.Scanner;
import java.util.ArrayList;


public class IndexOfSmallest {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        while (true) {
            int input = Integer.valueOf(scanner.nextLine());
            if (input == 999) {
                break;
            }
            list.add(input);

        }



        int smallest = list.get(0);// calling the first 'item' we did
        int i = 0;// call an int
        int index = 0; //

        while ( i < list.size()) { // this makes us go through the list
            int valueInside = list.get(i); //open the box at index i
            if (valueInside < smallest) { // if the value inside the other box is smaller
                smallest = valueInside; // that value is now smaller
                index = i; // okay lock in index
            }
            i++; // next box check
        }
        System.out.println("the smallest number is" + smallest) ;
        System.out.println(" the index is " + index);

        }
    }
