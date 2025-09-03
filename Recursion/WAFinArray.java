// WAF to find the first occurence of an element in an array.

public class WAFinArray {
    public static int firstOccur(int arr[],int key,int i){
        if (i==arr.length) {
            return -1;
        }
        if (arr[i]==key) {
            return i;
        }
        return firstOccur(arr, key, i+1);
    }
    public static void main(String[] args) {
        int arr[] = {8,3,6,9,10,2,3};
        int key = 5;
        int i = 0;
        System.out.println(firstOccur(arr,key,i));
    }
}
