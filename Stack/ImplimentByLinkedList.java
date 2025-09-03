// import java.util.*;

public class ImplimentByLinkedList {
    static class Node{
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    static class Stack {
        public Node head = null;

        boolean isEmpty() {
            if (head == null) {
                return true;
            }
            return false;
        }

        //push
        void push(int data) {
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
        }

        //pop
        int pop() {
            if (isEmpty()) {
                return -1;
            }
            int top = head.data;
            head = head.next;
            return top;
        }

        //peak
        int peek() {
            if (isEmpty()) {
                return -1;
            }

            return head.data;
        }

        public void print() {
            Node temp = head;
            while (temp != null) {
                System.out.println(temp.data);
                temp = temp.next;
            }
        }

    }
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(5);
        s.print();
        s.pop();
        s.print();
        System.out.println(s.isEmpty());
        s.pop();
        s.pop();
        s.print();
        System.out.println(s.isEmpty());
        s.print();
        s.pop();
        s.pop();
        System.out.println(s.isEmpty());
        s.print();
    }
}
