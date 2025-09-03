// Largest number in array.

// import java.util.*;
public class largestnumUsingFunction {
    public static int largest_num(int arr[]){
        int largest=Integer.MIN_VALUE;
        int smallest=Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]>largest) {
                largest=arr[i];
            }
            if(arr[i]<smallest){
                smallest=arr[i];
            }
        }
        System.out.println(smallest);
        return (largest);
    }
    public static void main(String[] args) {
        int arr[]={1,2,33,6,7,9,8,4,-34,5};
        System.out.println(largest_num(arr));
    }
}
