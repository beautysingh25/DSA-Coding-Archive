/* Tiling Problem
 * Given a "2*n" board and tiles of size "2*1",count the number of ways to tile the given board using the
 * 2*1 tiles.
 * (A tile can either be placed horizontally or vertically.)
 */

public class Tiling {
    public static int tilingPrblm(int n){  //2*n
        // base case
        if (n==0 || n==1) {
            return 1;
        }

        // Vertically 
        int fnm1 = tilingPrblm(n-1);

        // Horizontally
        int fnm2 = tilingPrblm(n-2);

        int totalWays = fnm1 + fnm2;
        return totalWays;
    }
    public static void main(String[] args) {
        int n = 5;
        System.out.println(tilingPrblm(n));

    }
}
