import java.util.*;

public class RootToLeaf {
    static class Node{
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = this.right = null;
        }
    }
    public static void printPath(List<Integer> path){
        for(int val : path) {
            System.out.print(val + " -> ");
        }
        System.out.println("null");
    }
    public static void rootLeafPath(Node root, List<Integer> path) {
        if (root == null) {
            return;
        }
         path.add(root.data);
        if (root.left == null && root.right == null) {
            printPath(path);
        }
       

        rootLeafPath(root.left, path);
        rootLeafPath(root.right, path);
        path.remove(path.size() -1);

    
    }
    public static Node insert(Node root, int val) {
        if (root == null) {
            root = new Node(val);
            return root;
        }
        if(root.data < val) {
            root.right = insert(root.right, val);
        }else{
            root.left = insert(root.left, val);
        }
        return root;
    }
    public static void main(String[] args) {
        int values[] = {8,5,3,1,4,6,10,11,14};
        Node root = null;

        for(int i = 0; i < values.length; i++) {
            root = insert(root, values[i]);
        }

        rootLeafPath(root, new ArrayList<>());

    }
}
