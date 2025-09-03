public class BasicQue {
    public class Node {
        int data;
        Node next;

        public Node (int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size = 0;

    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            size++;
            return;
        }          
        newNode.next = head;
        head = newNode;
        size++;
        return;
    }

    public void addAtMiddle(int data, int index) {
        if (index == 0) {
            addFirst(data);
        }else if (index == size) {
            addLast(data);
        }
        else {
            Node newNode = new Node(data);
            Node temp = head;
            int i = 0;
            while (i < index - 1) {
                temp = temp.next;
                i++;
            }
            newNode.next = temp.next;
            temp.next = newNode;
            size++;

        }
       
        
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail =newNode;
            size++;
            return;
        }
        tail.next = newNode;
        tail = newNode;
        size++;
    }

    public void dltFirst() {
        if (head == null) {
            System.out.println("LinkedList is empty.");
            return;
        }
        if (size == 1) {
            head = tail = null;
            size--;
            return;
        }
        head = head.next;
        size--;

    }

    public void dltLast() {
        if (size == 0 || size == 1) {
            dltFirst();
        }
        Node temp = head;
        int i = 0;
        while (i < size - 2) {
            temp = temp.next;
            i++;
        }
        tail = temp;
        tail.next = null;
        size--;
    }

    public void dltFromMiddle(int index) {
        if (index <= 0) {
            dltFirst();
        }else if (index == size - 1) {
            dltLast();
        }else {
            Node temp = head;
            int i = 0;
            while (i < index - 1) {
                temp = temp.next;
                i++;
            }
            temp.next = temp.next.next;
            size--;
        }
    }

    public int get(int index) {
        if (index < 0 || index >= size) {
            return -1;
        }

        Node temp = head;
       for (int i = 0; i < index; i++) {
        temp = temp.next;
       }
        return temp.data;
    }

    public int Search(int key) {
        if (size == 0) {
            return -1;
        }
        Node temp = head;
        for (int i = 0; i < size; i++) {
            if (temp.data == key) {
                return i;
            }
            temp = temp.next;
        }
        return -1;
    }

    public int helperFun(Node head, int key) {
        if (head == null) {
            return -1;
        }
        if (head.data == key) {
            return 0;
        }
        int idx = helperFun(head.next, key);
        if (idx == -1) {
            return -1;
        }
        return idx + 1;
    }

    public int SearchByRec(int key) {
        return helperFun(head, key);
    }

    public void reverse() {
        Node prev = null;
        Node curr = tail = head;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;

        
    }
    public void print() {
        if (head != null) {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + "->");
                temp = temp.next;
            }
            System.out.print("null");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        BasicQue li = new BasicQue();
        li.addFirst(10);
        li.addLast(20);
        li.addFirst(5);
        li.addAtMiddle(15, 2);
        li.dltFirst();
        li.addFirst(8);
        li.dltLast();
        li.addLast(30);
        li.dltFromMiddle(2);
        li.print();
        System.out.println("size = " + size);
        System.out.println("element found at index 2 is = " + li.get(2));
        System.out.println("key found at index : " + li.Search(10));
        System.out.println("key found at index : " + li.SearchByRec(30));
        li.reverse();
        li.print();
    }
}


