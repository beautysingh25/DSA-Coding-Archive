import java.util.HashSet;

public class DistinctEleCount {
    public static int distinctCount(int nums[]){
        HashSet<Integer> ele = new HashSet<>();

        for (Integer num : nums) {
            ele.add(num);
        }
        return ele.size();
    }


    public static void main(String[] args) {
        int nums[] = {4,3,2,5,6,7,3,4,2,1};
        System.out.println(distinctCount(nums));

    }
}
