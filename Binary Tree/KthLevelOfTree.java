import java.util.*;

public class KthLevelOfTree {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public static void kthLevel(Node root, int k) {
        if (root == null) {
            return;
        }
        
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        int count = 1;

        while (!q.isEmpty()) {
            Node currNode = q.remove();
            if (currNode == null) {
                
                System.out.println();
                if (q.isEmpty()) {
                    break;
                }else{
                    count++;
                    q.add(null);
                }
            }else{
                if (count == k) {
                    System.out.print(currNode.data+ " ");
                }
                if (currNode.left != null) {
                    q.add(currNode.left);
                }
                if (currNode.right != null) {
                    q.add(currNode.right);
                }
            }
        }
        
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right = new Node(3);
        root.right.right = new Node(7);
        root.right.left = new Node(6);

        kthLevel(root, 3);
    }
}
