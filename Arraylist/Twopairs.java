/* Pair Sum - 2, example- [6,10]
 * Find if any pair in a Sorted & Rotated ArrayList has a target sum.
 * list = [11,15,6,8,9,10], target = 16;
 */
import java.util.*;
public class Twopairs {
    public static boolean pairTwo(ArrayList<Integer> list, int target){
        int breakPoint = -1;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) > list.get(i+1)) { 
                breakPoint = i; //breaking point
                break;
            }
        }

        int n = list.size();
        int lp = breakPoint+1; //smallest
        int rp = breakPoint;  // largest

        while (lp != rp) {
            // case 1
            if (list.get(lp) + list.get(rp) == target) {
                return true;
            }

            // case 2
            if (list.get(lp) + list.get(rp) < target) {
                lp = (lp + 1) % n;
            }else{
                // case 3
                rp = (n + rp - 1) % n;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        // Add Elements
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);
        int target = 16;
        System.out.println(pairTwo(list,target));
    }
}
