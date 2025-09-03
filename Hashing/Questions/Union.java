package Hashing.Questions;

import java.util.HashSet;

public class Union {

    public static int CountUnion(int arr1[], int arr2[]){
        HashSet<Integer> union = new HashSet<>();

        for (Integer i : arr1) {
            union.add(i);
        }
        for (Integer j : arr2) {
            union.add(j);
        }
        return union.size();
    }

    public static void main(String[] args) {
        int arr1[] = {7, 3, 9};
        int arr2[] = {6, 0, 8, 2, 9, 4};

        System.out.println(CountUnion(arr1, arr2));
    }
}