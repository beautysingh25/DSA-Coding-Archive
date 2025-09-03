// WAF to find the last occurence of an element in an array.

public class WAFlastOccur {
    public static int lastOccur(int arr[],int key,int i){
        if (i==-1) {
            return -1;
        }
        if (arr[i]==key) {
            return i;
        }
        return lastOccur(arr, key, i-1);
    }
    public static void main(String[] args) {
        int arr[] = {2,6,4,9,4,3};
        int key = 5;
        int i=arr.length-1;
        System.out.println(lastOccur(arr,key,i));
    }
}
