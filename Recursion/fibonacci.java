// Print Nth fibonacci number

public class fibonacci {
    public static int printFibonacci(int n){
        if (n==1) {
            return 1;
        }else if (n==0) {
            return 0;
        }
        int nthfibo = printFibonacci(n-1) + printFibonacci(n-2);
        return nthfibo;
    }
    public static void main(String[] args) {
        int n = 26;
        
        System.out.println(printFibonacci(n));
    }
}
