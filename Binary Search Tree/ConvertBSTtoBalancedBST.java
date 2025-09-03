import java.util.*;
public class ConvertBSTtoBalancedBST {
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
    public static Node insert(Node root, int val) {
        if (root == null) {
            root = new Node(val);
            return root;
        }
        if (root.data > val) {
            root.left = insert(root.left, val);
        }else{
            root.right = insert(root.right, val);
        }
        return root;
    }
    public static void inorder(Node root, List<Integer> list) {
        if (root == null) {
            return;
        }
        inorder(root.left, list);
        list.add(root.data);
        inorder(root.right, list);
    }
    public static Node createBST(List<Integer> list, int s, int e) {
        if (s > e) {
            return null;
        }
        int mid = (s+e)/2;
        Node root = new Node(list.get(mid));
        root.left = createBST(list, s, mid-1);
        root.right = createBST(list, mid+1, e);
        return root;
    }
    public static Node balancedBST(Node root){
        List<Integer> list = new ArrayList<>();
        inorder(root, list);
        root = createBST(list, 0, list.size()-1);
        return root;
    }
    public static void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void main(String[] args) {
        Node root = new Node(8);
        root.left = new Node(6);
        root.left.left = new Node(5);
        root.left.left.left = new Node(3);

        root.right = new Node(10);
        root.right.right = new Node(11);
        root.right.right.right = new Node(12);

        root = balancedBST(root);
        preorder(root);
    }
}