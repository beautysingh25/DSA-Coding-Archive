// public package Arraylist;
import java.util.*;

class Operations {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        // Add elements
        list.add(2);
        list.add(4);
        list.add(8);
        list.add(10);
        System.out.println(list);

        // Get element
        int value = list.get(3);
        System.out.println(value);

        // Remove Element
        list.remove(2);
        System.out.println(list);

        // set element at index
        list.set(2, 8);
        System.out.println(list);

        // contains element
        System.out.println(list.contains(6));
        System.out.println(list.contains(8));

        list.add(2,6);
        list.add(4,10);
        System.out.println(list);

        // size()
        System.out.println(list.size());

        // Iteration
        for(int i = 0; i < list.size(); i++){
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
    }
    
}