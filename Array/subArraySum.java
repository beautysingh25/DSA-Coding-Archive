public class subArraySum {
    public static void subArray_sum(int arr[]){
        for (int i = 0; i < arr.length; i++) {
            int sum=0;
            for (int j = i; j < arr.length; j++) {
                for (int k= i; k <= j; k++) {
                    System.out.print(arr[k]+" ");
                    sum=sum+arr[k];
                }
                System.out.println("sum="+sum);
                System.out.println();
            }           
        }      
    }
    public static void main(String[] args) {
        int arr[]={1,-2,6,-1,3};
        subArray_sum(arr);
    }
}