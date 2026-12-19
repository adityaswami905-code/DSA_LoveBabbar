package DSA_LoveBabbar.Binary_Tree;

public class basics {

    static class Node{

        int val;
        Node left;
        Node right;

        Node(int val){

            this.val = val;
        }
    }

    private static void display(Node root){

        if( root == null ) return;
        System.out.print(root.val+" ");
        display(root.left);
        // Saare left elements print kar dega
        display(root.right);
        // Saare right elements print kar dega
    }

    private static int size(Node root){

//        if( root == null ) return 0;
//
//        int leftSize = size(root.left);
//        int rightSize = size(root.right);
//
//        return 1 + leftSize + rightSize;

        return ( root == null) ?
                             0 : 1 + (size(root.left)) + (size(root.right));
    }

    private static int sum(Node root){

        return (root == null ) ?
                             0 : root.val + (sum(root.left)) + (sum(root.right));
    }

    private static int product(Node root){

        return ( root == null ) ?
                1 : root.val * (product(root.left)) * (product(root.right));
    }

    private static int max(Node root){

        return ( root == null ) ?
                Integer.MIN_VALUE : Math.max(root.val, Math.max(max(root.left),max(root.right)));
    }

    private static int min(Node root){

        return ( root == null ) ?
                Integer.MAX_VALUE : Math.min(root.val, Math.min(min(root.left),min(root.right)));

    }

    static void main() {

        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(-1);
        Node e = new Node(4);
        Node f = new Node(5);
        Node g = new Node(-2);
        //      1
        //     / \
        //    2   3
        //   / \ / \
        //  -1 4 5 -2
        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.left = f; c.right = g;

        display(a);
        System.out.println();
        System.out.println(size(a));
        System.out.println("Sum of the nodes: " + sum(a));
        System.out.println("Product of the nodes: " + product(a));

        System.out.println("Max Node: " + max(a));
        System.out.println("Min Node: " + min(a));

        System.out.println("Levels: " + level(a));
    }

    private static int level(Node root) { // Kam ki Cheez hai

        if( root == null ) return 0;

        return 1 + Math.max(level(root.left),level(root.right));
    }
}
