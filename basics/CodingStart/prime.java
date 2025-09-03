import java.util.*;

public class prime {
  public static void main(String[] args) {
        
    int div=2;
    System.out.println("enter a number:");
    Scanner input=new Scanner(System.in);
    int n=input.nextInt();
       
    while (div<n) {
      if (n%div==0) {
        System.out.println("not prime.");
        break;
      }
      else
        div++;     
    }
    input.close();
    if (div==n) {
      System.out.println("prime.");

    }
    if (n==1) {
      System.out.println(" not prime.");

    }

//     System.out.println("enter a number:");
//     Scanner input=new Scanner(System.in);
//     int n=input.nextInt();
//     boolean isPrime=true;
//     for (int i = 2; i < n; i++) {
//       if (n%i==0) {
//         isPrime=false;
//       }
//     }
//     if (isPrime==true) {
//       System.out.println("prime");
//     }
//     else
//       System.out.println("not prime.");

      input.close();
  }    
}   


