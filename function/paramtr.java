import java.util.Scanner;

public class paramtr {

    public static int printSum(int a,int b){ //formal parametr
        int sum=a+b;
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int sum=printSum(a, b);//arguments or actual parameter
        System.out.println("sum is="+sum);
        sc.close();
    }
}