/*      Activity Section

    you are given an activities with their start and end times. select the maximum number of 
    activities that can be performed by a single person, assuming that a person 
    can only word on a single activity at a time. Activities are sorted 
    according to the end time.

                start[] = {5, 1, 3, 0, 5, 8};               Total activities = 4  
                end[]   = {9, 2, 4, 6, 7, 9};                 A1 A2 A4 A5
 */

import java.util.*;

public class ActivitySectionWithSorting {
    public static void main(String[] args) {
        int start[] = {5,1,3,0,5,8};
        int end[]   = {9,2,4,6,7,9};

        //Store activities as [index, start time, end time]
        int activities[][] = new int[start.length][3];
        for(int i = 0; i < start.length; i++) {
            activities[i][0] = i;  // activity index
            activities[i][1] = start[i];  // start time
            activities[i][2] = end[i];  // end time
        }
        // Sort activities by end time (greedy choice)
        //lambda function(shortform) for sorting
        Arrays.sort(activities, Comparator.comparing(o -> o[2]));

        // Select the first activity
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(activities[0][0]);
        int maxAct = 1;
        int lastTime = activities[0][2];

        for(int i = 1; i < activities.length; i++) {
            if (activities[i][1] >= lastTime) {
                maxAct++;
                ans.add(activities[i][0]);
                lastTime = activities[i][2];
            }
        }

        System.out.println("total activities = " + maxAct);

        for(int i = 0; i < ans.size(); i++) {
            System.out.print("A" + ans.get(i) + " ") ;
        }


    }
}
