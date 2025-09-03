// package Arraylist;
import java.util.*;

public class swap {
    public static void swapElement(ArrayList<Integer> list , int idx1, int idx2){
        int temp = list.get(3);
        list.set(3, list.get(1));
        list.set(1, temp);
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        // Add Elements
        list.add(2);
        list.add(25);
        list.add(9);
        list.add(3);
        list.add(33);

        System.out.println(list);
        int idx1 = 1, idx2 = 3;
        swapElement(list,idx1,idx2);
        System.out.println(list);
    }
}
