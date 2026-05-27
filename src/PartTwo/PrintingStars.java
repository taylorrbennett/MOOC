package PartTwo;
import java.util.Scanner;
public class PrintingStars {

    public static void printStars(int number) {
        for (int i = 0; i < number; i++) {
            System.out.print("*");
        }
        System.out.println("");
    }
    public static void printSquare(int size) {
    for (int i = 0; i< size; i++) {
        printStars(size);
        }
    }
    public static void printRectangle(int width, int height) {
        for (int i = 0; i < height; i++) {
            printStars(width);


        }
    }
    public static void printTriangle(int size) {
        for (int i = 0; i <= size; i++) {
            printStars(size - size + i);
        }

    }
    public static void printSpaces(int number) {
        for(int i = 0; i<= number; i++) {
            System.out.print(" ");
        }
    }
    public static void printRightTriangle(int size) {
       for(int i = 0; i <= size; i++) {
           printSpaces(size - i);
           printStars(size - size + i);
       }

    }
    public static void christmasTree(int height) {
        for (int i = 1;  i <= height; i++) {
            printSpaces(height - i);
            printStars(2 * i - 1);
        }
        for (int j = 0; j < 2; j++) {
            printSpaces(height - 2);
            printStars(3);
        }
    }

        public static void main(){
            printStars(5);
            printStars(3);
            printStars(9);

            printSquare(4);

            printRectangle(17,3);

            printTriangle(4);

            printRightTriangle(4);

            christmasTree(4);
        }
}
