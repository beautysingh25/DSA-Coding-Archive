/*  Grid Ways
 *  Find number of ways to reach from (0,0) to (N-1,M-1) in a N*M Grid.
 *  Allowed moves -> right or down.
 */

public class Gridways {
    public static int totalWays(int i, int j, int n, int m) {
        //base case
        if (i == n-1 && j == m-1) {
            return  1;
        }else if(i == n || j == m) {
            return 0;
        }

        //Recursion

        int w1 = totalWays(i+1, j, n, m);
        int w2 = totalWays(i, j+1, n, m);
        return w1 + w2;

    }
    public static void main(String[] args) {
        int n = 7, m = 3;
        System.out.println("number of ways = " + totalWays(0, 0, n, m));
    }
}