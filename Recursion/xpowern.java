// Find x to the power n.

public class xpowern {
    // Method 1st.
    public static int printPow(int x,int n){
        if (n==0) {
            return 1;
        }
        return x * printPow(x, n-1);
    }

    // Method 2nd.
    public static int optimizedPow(int a,int n){
        if (n==0) {
            return 1;
        }
        // int halfPowSq = optimizedPow(a, n/2) * optimizedPow(a, n/2);
        // another way
        int halfPow = optimizedPow(a, n/2);
        int halfPowSq = halfPow * halfPow;

        // n is odd
        if (n%2!=0) {
            halfPowSq = a * halfPowSq;
        }
        return halfPowSq;
    }
    public static void main(String[] args) {
        int x=2;
        int n=5;
        System.out.println(printPow(x,n));
        System.out.println(optimizedPow(x, n));
    }
}
