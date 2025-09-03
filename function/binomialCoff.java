import java.util.Scanner;

public class binomialCoff {
    public static long factorial(int n){
        long fact=1;
        for (int i = 1; i <= n; i++) {
            fact=fact*i;
        }
        return fact;
    }
    public static long binomialCof(int n,int r)
    {
        long n_fact=factorial(n);
        long r_fact=factorial(r);
        long nmr_fact=factorial(n-r);
        long bi_coff = n_fact/(r_fact*nmr_fact);
        return bi_coff;
    }
    public static void main(String[] args) {
        System.out.println("enter n and r respectively:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int r=sc.nextInt();
        System.out.println(binomialCof(n, r));
        sc.close();
    }
}
