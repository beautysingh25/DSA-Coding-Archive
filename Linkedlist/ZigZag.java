/*              ZIG - ZAG LINKED LIST
 * For a linked list of the form: L(1)->L(2)->L(3)->L(4)..->L(n-1)->L(n)
 * convert it into a zig-zag form i.e.: L(1)->L(n)->L(2)->L(n-1)->L(3)->L(n-2).....
 */



public class ZigZag {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;

    public void zigzag(){
        // find mid
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node mid = slow;


        // reverse 2nd half
        Node curr = mid.next;
        mid.next = null;
        Node prev = null;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next; 
        }
        Node left = head;
        Node right = prev;
        Node nextL, nextR;

        // alt - merge zig-zag merge
        while (left != null && right != null) {
            nextL = left.next;
            left.next = right;
            nextR = right.next;
            right.next = nextL;

            left = nextL;
            right = nextR;
        }
    }
    public void addFirst(int data){
        // step1 = create new node
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }

        // step2 - newNode next = head
        newNode.next = head; //link

        // steps - head = newNode
        head = newNode;  
    }
    public void addLast(int data){
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode; 
    }
    public void print(){
        if (head == null) {
            System.out.println("Linked List is empty.");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data+" -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        ZigZag ll = new ZigZag();
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(6);
        ll.addFirst(8);
        ll.addFirst(5);
        ll.print();
        ll.zigzag();
        ll.print();
    }
}
