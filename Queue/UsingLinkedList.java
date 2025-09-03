// import java.util.*;

public class UsingLinkedList {
    static class Node {
        int data;
        Node next;

        Node (int data) {
            this.data = data;
            next = null;
        }
    }
    static class Queue {
        static Node head = null;
        static Node tail = null;

        // isEmpty
        public boolean isEmpty() {
            return head == null && tail == null;
        }
        // add
        public void add(int data) {
            Node newNode = new Node(data);
            if (isEmpty()) {
                head = tail = newNode;
                return;
            }
            tail.next = newNode;
            tail = newNode;
        }
        // remove
        public int remove() {
            if (isEmpty()) {
                System.out.println("queue is empty.");
                return -1;
            }
            int result = head.data;
            head = head.next;
            if (head == null) {
                tail = null;
            }
            return result;

        }
        // peek
        public int peek() {
            if (isEmpty()) {
                System.out.println("queue is empty.");
                return -1;
            }
            return head.data;
        }

        // print
        public void print() {
            Node temp = head;
            while (temp != null) {
                System.out.println(temp.data);
                temp = temp.next;
            }
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue();
        System.out.println(q.isEmpty());
        q.add(1);
        q.add(2);
        q.add(3);
        q.print();
        System.out.println(q.isEmpty());
        System.out.println(q.peek());
        System.out.println(q.remove());
        System.out.println(q.remove());
        System.out.println(q.remove());
        System.out.println(q.isEmpty());
    }
}
