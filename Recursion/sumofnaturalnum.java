//  Print Sum of n natural numbers.

public class sumofnaturalnum {
    public static int printSum(int n){
        if (n==1) {
            return 1;
        }
        int sum = n + printSum(n-1);
        return sum;
    }
    public static void main(String[] args) {
        int n = 20;
        System.out.println(printSum(n));
    }
}
