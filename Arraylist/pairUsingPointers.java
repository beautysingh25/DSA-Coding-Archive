
/* Pair Sum - 1 for example [2,3] if even one possible value is there it will return true.
 * Find if any pair in a Sorted ArrayList has a target sum.
 * list = [1,2,3,4,5,6], target = 5;
 */

import java.util.*;
public class pairUsingPointers {
    public static boolean findTargetSum(ArrayList<Integer> list, int target){
        int lp = 0;
        int rp = list.size()-1;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(lp)+list.get(rp) == target) {
                return true;
            }else if (list.get(lp)+list.get(rp) < target) {
                lp++;
            }else{
                rp--;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        // Add Elements
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        int target = 5;
        System.out.println(findTargetSum(list,target));
    }
}
