// Keeps entering numbers till user enters a multiple of 10

import java.util.*;
public class breakQuestion {
    public static void main(String[] args) {
        int num;
        Scanner input=new Scanner(System.in);
        do{
            System.out.print("enter number:");
            num=input.nextInt();
            System.out.println(num);
            if (num%10==0) {
                break;
            }
        }while(true);
        input.close();
    }
}
