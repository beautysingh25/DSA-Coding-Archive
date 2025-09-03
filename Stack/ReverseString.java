// Reverse a String using a Stack

import java.util.*;

public class ReverseString {
    public static String reverseStr(String str) {
        Stack<Character> c = new Stack<>();
        int i = 0;
        while (i < str.length()) {
            c.push(str.charAt(i));
            i++;
        }

        StringBuilder result = new StringBuilder("");
        while (!c.isEmpty()) {
            char curr = c.pop();
            result.append(curr);
        }

        return result.toString();
        
    }
    public static void main(String[] args) {
       String  str = "Hello World";
    //    String result = reverseStr(str);

       System.out.println(reverseStr(str));
    }
}
