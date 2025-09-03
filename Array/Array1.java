
import java.util.*;

public class Array1{
    public static void main(String[] args) {
        
        
        int arr[]=new int[ 20];
        System.out.println("enter arr elements:");
        Scanner sc = new Scanner(System.in);
        arr[0]=sc.nextInt();
        arr[1]=sc.nextInt();
        arr[2]=sc.nextInt();
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        arr[2]=100;
        System.out.println(arr[2]);
        int percentage=(arr[0]+arr[1]+arr[2])/3;
        System.out.println("per="+ percentage);

        System.out.println(arr.length);

        
        sc.close();
    }
}