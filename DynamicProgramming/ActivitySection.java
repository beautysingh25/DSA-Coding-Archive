/*      Activity Section

    you are given an activities with their start and end times. select the maximum number of 
    activities that can be performed by a single person, assuming that a person 
    can only word on a single activity at a time. Activities are sorted 
    according to the end time.

                Start = [1,3,5,0,5,8];
                End = [2,4,9,6,7,9];              and = 4 (A0, A1, A4 & A5)
 * 
 */


 import java.util.*;
 public class ActivitySection {
 
    public static void main(String[] args) {
        int start[] = {1,3,5,0,5,8};
        int end[] = {2,4,9,6,7,9};

        ArrayList<Integer> ans = new ArrayList<>();
        //1st activity
        int maxAct = 1;
        ans.add(0);
        int endLast = end[0];

        for(int i = 1; i < end.length; i++) {
            if (start[i] >= endLast) {
                maxAct++;
                ans.add(i);
                endLast = end[i];
            }
        }

        System.out.println("total activities = " + maxAct);

        for(int i = 0; i < ans.size(); i++) {
            System.out.print("A" + ans.get(i) + " ");
        }

    }
 }