/*  Given an Integer array of size n, find the element 
 * which occurs more than n/3 times.
 * 
 *      nums[] = {1,3,2,5,1,3,1,5,1}
 */


import java.util.*;

public class MajorityEle {
    public static int findEle(int nums[]){
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++){
            // if(map.containsKey(nums[i])){
            //     map.put(nums[i], map.get(nums[i]) + 1);
            // }else{
            //     map.put(nums[i], 1);
            // }

            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

        }

    //    Set<Integer> keySet = map.keySet();

        for(int key : map.keySet()){
            if(map.get(key) > n/3){
                return key;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int nums[] = {1,3,2,5,1,3,1,5,1};
        System.out.println(findEle(nums));
    }
}
