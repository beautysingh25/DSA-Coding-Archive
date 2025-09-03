// prefix method ->  prefix[end] -prefix[start - 1] 

public class maxsubarray_Sum {
    public static void findSum(int nums[]) {
        int max_sum = Integer.MIN_VALUE;
        int currSum = 0;
        int prefix[] = new int[nums.length];
        prefix[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        for (int i = 0; i < nums.length; i++){
            for (int j = i; j < nums.length; j++) {
                currSum = i == 0 ? prefix[j] : prefix[j] - prefix[i - 1];
                if (max_sum < currSum) {
                    max_sum = currSum;
                }
            }
        }
        System.out.println("max sum = " + max_sum);
    }

    public static void main(String[] args) {
        int nums[] = {1,-2, 6, -1, 2};
        findSum(nums);
    }
}