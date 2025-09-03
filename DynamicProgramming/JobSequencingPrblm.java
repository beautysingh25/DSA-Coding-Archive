/*  JOB SEQUENCING PROBLEM
 * Given an array of jobs where every job has a deadline and profit 
 * if the job is finished before the deadline. 
 * It is also given that every job takes a single unit of time, 
 * so the minimum possible deadline for any job is 1. 
 * Maximum the total profit if only one job can be scheduled at a time.
 * 
 *          JOB A = 4, 20
 *          JOB B = 1, 10
 *          JOB C = 1, 40
 *          JOB D = 1, 30          Ans = C & A, Profit = 40+20 = 60;
 */

import java.util.*;

public class JobSequencingPrblm {
    static class Job {
        int deadline;
        int profit;
        int id;
        public Job(int i, int d, int p){
            id = i;
            deadline = d;
            profit = p;
        }
    }
    public static void main(String[] args) {
        int jobInfo[][] = {{4,20},{1,10},{1,40},{1,30}};

        ArrayList<Job> jobs = new ArrayList<>();
        for(int i = 0; i < jobInfo.length; i++) {
            jobs.add(new Job(i, jobInfo[i][0], jobInfo[i][1]));
        }
        // Sort jobs in descending order of profit
        Collections.sort(jobs, (obj1, obj2) -> obj2.profit-obj1.profit);

        // descending order of profit

        ArrayList<Integer> seq = new ArrayList<>();
        int time = 0;

        // to keep track of used time slots
        boolean[] slot = new boolean[jobs.size()];

        for(Job curr : jobs) {
             // try to find a free slot from curr.deadline-1 to 0
            for (int j = Math.min(jobs.size(), curr.deadline) - 1; j >= 0; j--) {
                if (!slot[j]) {
                    slot[j] = true;
                    seq.add(curr.id);
                    break;
                }
            }
        }

        //print seq
        System.out.println("max jobs = " + seq.size());
        int totalProfit = 0;
        for(int id : seq) {
            System.out.println("Job" + (char)('A' + id) + " ");
            totalProfit += jobInfo[id][1];
        }
        System.out.println("\nTotal Profit = " + totalProfit);
    }
}
