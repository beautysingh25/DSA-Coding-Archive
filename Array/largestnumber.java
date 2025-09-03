// import java.util.*;
public class largestnumber {
    public static void main(String[] args) {
       int arr[]={1,2,6,8,9,0,4,5};
       int largest=Integer.MIN_VALUE;
       for (int i = 0; i < arr.length; i++) {
            if (arr[i]>largest) {
                largest=arr[i];
            }
       } 
       System.out.println(largest);
    }
}