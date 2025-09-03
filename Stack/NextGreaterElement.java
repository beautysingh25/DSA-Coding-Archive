/*   NEXT GREATER ELEMENT
 * 
 * The next greater element of some element x in an array 
 * is the first greater element that is to the right of x 
 * in the same array.
 * 
 * arr = [6, 8, 0, 1, 3]
 * 
 * next Greater = [8, -1, 1, 3, -1]
 */

import java.util.*;;

public class NextGreaterElement {
    public static void findNextGreater(int arr[], int nextGreater[]) {
        Stack<Integer> s = new Stack<>();

        for (int i = arr.length - 1; i >= 0; i--) {
            while (!s.isEmpty() && arr[s.peek()] <= arr[i]) {
                s.pop();
            }

            if (s.isEmpty()) {
                nextGreater[i] = -1;
            }else {
                nextGreater[i] = arr[s.peek()];
            }

            s.push(i);
        }
    }

    public static void main(String[] args) {
        int arr[] = {8,3,5,9,6,0};
        int nextGreater[] = new int[arr.length];
        findNextGreater(arr, nextGreater);

        for (int i = 0; i < nextGreater.length; i++) {
            System.out.print(nextGreater[i] + " ");
        }
    }
}