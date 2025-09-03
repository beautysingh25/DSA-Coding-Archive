import java.util.*;
public class className {
    public static void main(String[] args) {
        // we will pass Comparator.reverseOrder() to reverse the logic - decending order.
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        pq.add(3);
        pq.add(4);
        pq.add(1);
        pq.add(7);

        while (!pq.isEmpty()) {
            System.out.print(pq.peek() + " "); // o(1)
            pq.remove(); //O(logn)
        }
    }
}