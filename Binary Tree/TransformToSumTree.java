public class TransformToSumTree {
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
    public static int transformSum(Node root){
        if (root == null) {
            return 0;
        }
        int leftChild = transformSum(root.left);
        int rightChild = transformSum(root.right);

        int oldVal = root.data;  

        root.data = leftChild + rightChild;

        return oldVal + root.data;
    }
    public static void preOrder(Node root) {
        if (root == null) {
            return;
        }

        System.out.print(root.data +" ");
        preOrder(root.left);
        preOrder(root.right);
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right = new Node(3);
        root.right.right = new Node(6);
        
        transformSum(root);
        preOrder(root);
    }
}
