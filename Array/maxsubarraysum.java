public class maxsubarraysum {
    public static void max_sum(int nums[]){
        
        int maxSum=Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            for(int j=i;j<nums.length;j++){
                int currSum=0;  
                for(int k=i;k<=j;k++){
                    currSum+=nums[k];
                }
                System.out.println(currSum);
                if(maxSum<currSum){
                    maxSum=currSum;
                }
            }
        }
        System.out.println("max sum="+maxSum);
    }
    public static void main(String[] args) {
        int nums[]={1,-2,6,-1,3};
        max_sum(nums);
       
    }
}    
