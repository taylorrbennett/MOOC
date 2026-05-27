package PartOne;
import java.util.Scanner;

public class LeapYear {
    public static void main() {
        Scanner reader = new Scanner(System.in);
        System.out.println("enter year");
        int year = Integer.valueOf(reader.nextLine());

        if (year % 4 != 0) {
            System.out.println("The year isnt a leap year");
        } else if (year % 100 == 0 && year % 400 == 0) {
            System.out.println("leap year");
        } else if (year % 100 == 0 && year % 400 != 0) {
            System.out.println("not a leap year ");
        } else if (year % 4 == 0) {
            System.out.println("leap yearr");

        } else {
            System.out.println("idk");
        }
    }}
