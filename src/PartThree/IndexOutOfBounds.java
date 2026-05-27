package PartThree;
import java.util.ArrayList;

public class IndexOutOfBounds {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("First");
        list.add("Second");


        System.out.println(list.get(-1));
        // TODO: Access an index that results in an IndexOutOfBoundsException
    }
}