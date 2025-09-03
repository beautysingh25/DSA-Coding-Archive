// package AdvancedPattern;

public class trangleOf01 {
   
    public static void trangle_01(int n){
        // int a=1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <=i; j++) {
                if ((i+j)%2==0) {  //even
                    System.out.print("1");
                }else{
                    System.out.print("0");
                }
                // if (a==1) {`
                //     System.out.print(a+" ");
                //     a=0;
                // }else{
                //     System.out.print(a+" ");
                //     a=1;
                // } 
            }
            // if (i%2==0) {
            //     a=1;
            // }else{
            //     a=0;
            // }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        trangle_01(5);
    }
}