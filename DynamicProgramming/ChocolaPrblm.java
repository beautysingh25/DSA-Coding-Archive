/*  Chocola Problem
 We are given a bar of chochalate composed of m*n square pieces.
 One should break the chochalate into single squares.
 Each break of a part of the chochalate is charged a cost expressed by a positive integer.
 This cost does not depend on the size of the part that is being broken but only depends on
 the line the break goes along. Let us denote the costs of breaking along consecutive vertical lines
 with x1, x2, ...xm-1 and along horizontal lines with y1, y2, ...,yn-1.
 Compute the minimal cost of breaking the whole chochalate into single squares.


 * 
 */

import java.util.*;
public class ChocolaPrblm {
    public static void main(String[] args) {
        int n = 4, m = 6;
        Integer horCost[] = {2,1,3,1,4};
        Integer verCost[] = {4,1,2};

        Arrays.sort(verCost, Collections.reverseOrder());
        Arrays.sort(horCost, Collections.reverseOrder());

        int hp = 1, vp = 1;
        int h = 0, v = 0;
        int minCost = 0;

        while (h < horCost.length && v < verCost.length) {
            if (verCost[v] >= horCost[h]) {
                minCost += verCost[v] * hp;
                vp++;
                v++;
            }else{
                minCost += horCost[h] * vp;
                hp++;
                h++;
            }
        }
        while(v < verCost.length) {
            minCost += verCost[v] * hp;
            vp++;
            v++;
        }
        while (h < horCost.length) {
            minCost += horCost[h] * vp;
            hp++;
            h++;
        }

        System.out.println("total minimum cost = " + minCost);


    }
}
