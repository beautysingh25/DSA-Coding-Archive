// package Hashing.Questions;

import java.util.HashSet;

public class InterSectionCount {

    public static int CountInterSection(int arr1[], int arr2[]){
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }

        int count = 0;
        for (int i = 0; i < arr2.length; i++) {
            if (set.contains(arr2[i])) {
                count++;
                set.remove(arr2[i]);
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int arr1[] = {7, 3, 9};
        int arr2[] = {6, 0, 3, 2, 9, 4};
        System.out.println(CountInterSection(arr1, arr2));
    }
}
