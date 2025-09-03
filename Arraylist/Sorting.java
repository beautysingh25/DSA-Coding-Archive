// package Arraylist;
import java.util.ArrayList;
import java.util.Collections;

public class Sorting {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        // Add Elements
        list.add(2);
        list.add(25);
        list.add(9);
        list.add(3);
        list.add(33);
        System.out.println(list);

        Collections.sort(list);  //ascending order
        System.out.println(list);

        Collections.sort(list, Collections.reverseOrder());  //decending order
        System.out.println(list);

    }
}
