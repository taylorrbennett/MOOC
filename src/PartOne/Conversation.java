package PartOne;


import java.util.Scanner;

public class Conversation {
    public static void main(String[] args){
        Scanner reader = new Scanner(System.in);

        System.out.println("greetings, how are you");
        String first = reader.nextLine();


        System.out.println("oh tell me more");
        String second = reader.nextLine();


        System.out.println("see you soon");
        String third = reader.nextLine();

        System.out.println("you wrote this last " + third + "which ");
        System.out.println("preceded " + second);
        System.out.println(" the first was " + first );

        System.out.println("All together " + first + second + third);
    }

}
