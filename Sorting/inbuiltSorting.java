import java.util.*;
// import java.util.Collections;
public class inbuiltSorting {
    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int arr[]={5,2,9,14,3};
        // for accending order from index x to index y.
        Arrays.sort(arr,0,arr.length);
        // Arrays.sort(arr,Collections.reverseOrder());
        printArr(arr);
    }
}

// for reverse order we have to write INTEGER not int,
