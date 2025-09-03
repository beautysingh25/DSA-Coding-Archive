import java.util.*;

public class QueueReversal {
    public static void reverse(Queue<Integer> q) {
        Stack<Integer> s = new Stack<>();
        int size = q.size();
        while (!q.isEmpty()) {
            s.add(q.remove());
        }
        while (!s.isEmpty()) {
            q.add(s.pop());
        }
    }
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        reverse(q);

        while (!q.isEmpty()) {
            System.out.print(q.peek()+" ");
            q.remove();
        }
    }
}
