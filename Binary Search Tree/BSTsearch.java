/*  Binary search tree, search the key in this tree, if not return -1;*/

public class BSTsearch {
    static class Node{
        int data; 
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public static int search(Node root, int key) {
        if (root == null) {
            return -1;
        }
        if (root.data == key) {
            return root.data;
        }else if (root.data > key) {
            return search(root.left, key);
        }else{
            return search(root.right, key);
        }
    }
    
    public static void main(String[] args) {
        Node root = new Node(4);
        root.left = new Node(2);
        root.left.left = new Node(1);
        root.left.right = new Node(3);
        root.right = new Node(5);
        root.right.right = new Node(6);

        System.out.println(search(root, 7));
    }
}