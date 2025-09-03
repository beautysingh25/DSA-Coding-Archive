public class SizeOfBSTinBT {
    static class Node {
        int data;
        Node left, right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        } 
    }
    static class Info{
        boolean isBST;
        int size;
        int min;
        int max;

        Info(boolean isBST, int size, int min, int max) {
            this.isBST = isBST;
            this.size = size;
            this.min = min;
            this.max = max;
        }
    }
    static int maxBST = 0;
    public static int largestBst(Node root) {
        postorder(root);
        return maxBST;
    }
    public  static Info postorder(Node root) {
        if (root == null) {
            return new Info(true, 0, Integer.MAX_VALUE , Integer.MIN_VALUE);
        }

        Info left = postorder(root.left);
        Info right = postorder(root.right);

        if (left.isBST && right.isBST && root.data > left.max && root.data < right.min) {
            int size = left.size + right.size + 1;
            maxBST = Math.max(size, maxBST);
            return new Info(true, size, Math.min(root.data, left.min), Math.max(root.data, right.max));
        }
        return new Info(false, 0, 0, 0);
    }

    public static void main(String[] args) {
        Node root = new Node(50);
        root.left = new Node(30);
        root.left.left = new Node(5);
        root.left.right = new Node(20);

        root.right = new Node(60);
        root.right.left = new Node(45);
        root.right.right = new Node(70);
        root.right.right.left = new Node(65);
        root.right.right.right = new Node(80);

        largestBst(root);
        System.out.println(maxBST);
    }
}