// package Arraylist;
// import java.util.*;

public class MagicString {

    public static int magicString(String input1) {
        if (input1.length() == 1) {
            return 0; // Already a magic string
        }

        // Count occurrences of each character
        int[] charCounts = new int[26];
        for (char c : input1.toCharArray()) {
            charCounts[c - 'a']++;
        }

        // Find the most frequent character
        int maxCount = 0;
        for (int count : charCounts) {
            maxCount = Math.max(maxCount, count);
        }

        // Calculate the minimum number of steps
        int steps = input1.length() - maxCount;
        return steps; 
    }

    public static void main(String[] args) {
        String input = "aabbbcc";
        int steps = magicString(input);
        System.out.println("Minimum steps: " + steps);
    }
}
