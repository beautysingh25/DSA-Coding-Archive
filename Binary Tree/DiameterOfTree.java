import java.util.*;

public class DiameterOfTree {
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
    public static int findHeight(Node root) {
        if (root == null) {
            return 0;
        }

        int leftHeight = findHeight(root.left);
        int rightHeight = findHeight(root.right);
        return Math.max(leftHeight, rightHeight) + 1;
    }
    public static int findDia(Node root) {
            if (root == null) {
                return 0;
            }

            int leftDia = findDia(root.left);
            int leftHt = findHeight(root.left);
            int rightDia = findDia(root.right);
            int rightHt = findHeight(root.right);

            int selfDia = leftHt + rightHt + 1;
            return Math.max(selfDia, Math.max(leftDia, rightDia));
        }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.left.left = new Node(6);
        root.left.left.left.left = new Node(8);
        root.left.right = new Node(5);
        root.left.right.right = new Node(7);
        root.left.right.right.right = new Node(9);
        root.right = new Node(3);
        

        System.out.println(findDia(root));
    }
}
