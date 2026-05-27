package PartTwo;
import java.util.Scanner;

public class CarryOn {
    public static void main(){
        Scanner scanner = new Scanner(System.in);
        while(true){
            System.out.println("Shall we carry on?");
            String input = scanner.nextLine();
            if(input.equals("no")) {
                break;
            }

        }

    }
}
