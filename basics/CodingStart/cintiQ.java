// Display all numbers entered by user except multiple of 10;

import java.util.*;

public class cintiQ {
    public static void main(String[] args) {
      
        
        Scanner input=new Scanner(System.in);

        do{
            System.out.print("enter number:");
            int num=input.nextInt();
            if (num%10==0) {  
                continue;  
            }
            System.out.println(num);
            input.close();

        }while(true);

        
    }
}
