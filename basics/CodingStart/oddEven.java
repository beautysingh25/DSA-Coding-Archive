import java.util.Scanner;

public class oddEven {
    public static void main(String[] args) {
        
        // int num=24;
        // if (num%2==0) {
        //     System.out.println("even");
        // }
        // else
        // {
        //     System.out.println("odd");
        // }
        System.out.print("enter a number=");
        Scanner num=new Scanner(System.in);
        int number=num.nextInt();
        if (number%2==0) {
            System.out.println("even");
        }
        else
        {
            System.out.println("odd");
        }
        num.close();
    }
}
