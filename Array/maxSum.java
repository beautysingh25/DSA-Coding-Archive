// using kadans algorithm

public class maxSum {
    public static void maxSubArrSum (int nums[]) {
        int max_sum = nums[0];
        int currSum = 0;

        for (int i = 0; i < nums.length; i++) {
            currSum += nums[i];
            
            if (max_sum < currSum) {
                max_sum = currSum;
            }
            if (currSum < 0) {
                currSum = 0;
            }
        }
        System.out.println("max sum = " + max_sum);
    }

    public static void main(String[] args) {
        int nums[] = {-5, -2, -8, -1, -7};
        maxSubArrSum(nums);
    }
}