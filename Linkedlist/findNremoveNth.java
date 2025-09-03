// Find & Remove Nth node from End 
// iterative Approach

public class findNremoveNth {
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

    public void addMiddle(int idx, int data){
        if (idx == 0) {
            addFirst(data);
            return;
        }
       Node newNode = new Node(data);
       Node temp = head;
       int i = 0;
       
       while (i < idx-1) {
            temp = temp.next;
            i++;
        }

        //  i = idx-1; temp -> prev
        newNode.next = temp.next;
        temp.next = newNode;
    }
    public void deleteNthfromEnd(int n){
        // calculate size
        int sz = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            sz++;
        }

        if (n == sz) {
            head = head.next; //removeFirst
            return;
        }

        //sz - 1
        int i = 1;
        int iToFind = sz-n;
        Node prev = head;
        while (i < iToFind) {
            prev = prev.next;
            i++;
        }
        
        prev.next = prev.next.next;
        return;
    }
    public static void main(String[] args) {
        findNremoveNth ll  = new findNremoveNth();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(3);
        ll.addLast(4);
        ll.addMiddle(2,5);
        ll.print();
        ll.deleteNthfromEnd(3);
        ll.print();
    }
}

