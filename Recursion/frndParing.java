/* Friends Paring Problem
 * Given n friends,each one remain single or can be paired up with some other friend.
 * Each friend can be paired only once. Find out the total number of ways in which friends can remain 
 * single or can be paired up.
 */

public class frndParing {
    public static int friendsParing(int n){
        // base case
        if (n==1 || n==2) {
            return n;
        }
        /* 
        // Choice 
        // Single
        int fnm1 = friendsParing(n-1);
        //  Pair
        int fnm2 = (n-1) * friendsParing(n-2);
        // total
        int totalWays = fnm1 + fnm2;
        return (totalWays);
        */

        return friendsParing(n-1) + (n-1) * friendsParing(n-2);
    }
    public static void main(String[] args) {
        System.out.println(friendsParing(3));
    }
}
