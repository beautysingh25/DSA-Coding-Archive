/*          Indian Coins
 *  We are given an infinite supply of denominations [1,2,5,10,20,50,100,500,2000]
 *  Find min no. of coins/notes to make change for a value V.
 *      V = 121
 *      ans = 3 (100+20+1)
 *      V = 590
 *      ans = 4 (500+50+20+20)
 */

import java.util.*;
public class IndianCoins {
    public static void main(String[] args) {
        int coins[] = {1,2,5,10,20,50,100,500,2000};
        int v = 1158;

        Arrays.sort(coins);
        ArrayList<Integer> ans = new ArrayList<>();

        int coinsCount = 0;
        for(int i = coins.length - 1; i >= 0; i--){
            if (coins[i] <= v) {
                while (coins[i] <= v) {
                    coinsCount++;
                    ans.add(coins[i]);
                    v -= coins[i];
                }
            }
        }
        System.out.println("number of coins = " + coinsCount);

        for(int i = 0; i < ans.size(); i++) {
            System.out.print(ans.get(i) + " ");
        }
    }
}
