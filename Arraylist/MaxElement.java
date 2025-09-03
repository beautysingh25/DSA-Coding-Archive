// package Arraylist;
import java.util.*;

public class MaxElement {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        // Add Elements
        list.add(2);
        list.add(25);
        list.add(9);
        list.add(3);
        list.add(33);

        int max = Integer.MIN_VALUE;

        // ------first way to find max-----------

        // for(int i = 0; i < list.size(); i++){
        //     if (list.get(i) >= max) {
        //         max = list.get(i);
        //     }
        // }
        // System.out.println(max);

        // -----2nd way to find max------

        for(int i = 0; i < list.size(); i++){
            max = Math.max(max,list.get(i));
        }
        System.out.println("maximum element is: "+ max);


    }
}
