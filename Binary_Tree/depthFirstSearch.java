package DSA_LoveBabbar.Binary_Tree;

public class depthFirstSearch {

    // It is the depth wise traversal in Binary Tree
    // DFS(Depth First Search)

    static class Node{

        int val;
        Node left;
        Node right;

        Node(int val){

            this.val = val;
        }
    }

    static void main() {

        Node a = new Node(9);
        Node b = new Node(8);
        Node c = new Node(-7);
        Node d = new Node(-6);
        Node e = new Node(-5);
        Node f = new Node(4);
        Node g = new Node(3);

        //      9
        //     / \
        //    8  -7
        //   / \ / \
        // -6 -5 4  3

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.left = f; c.right = g;

        System.out.print("Preorder: ");
                preOrder(a);
        System.out.println();
        System.out.print("Inorder: ");
                inOrder(a);
        System.out.println();
        System.out.print("Postorder: ");
                postOrder(a);

    }

    private static void postOrder(Node root) {
        // Left Right Root
        if( root == null ) return;

        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.val + " ");

    }

    private static void inOrder(Node root) {
        // Left Root Right
        if( root == null ) return;

        inOrder(root.left);
        System.out.print(root.val + " ");
        inOrder(root.right);

    }

    private static void preOrder(Node root) {
        // Root Left Right
        if( root == null ) return;

        System.out.print(root.val + " ");
        preOrder(root.left);
        preOrder(root.right);
    }
}
