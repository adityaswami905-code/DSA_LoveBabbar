package DSA_LoveBabbar.Binary_Tree;

public class lcaInBT {

    //  LCA IN BINARY TREE

    /*

    Given the root of a binary tree with all unique values and two nodes value, n1 and n2.

Find the lowest common ancestor of the given two nodes. Both node values are always present in the Binary Tree.

Note: LCA is the first common ancestor of both the nodes n1 and n2 from bottom of tree.

Examples:

Input: root = [1, 2, 3, 4, 5, 6, 7], n1 = 4, n2 = 5
Output: 2
Explanation: LCA of 4 and 5 is 2.

Input: root = [1, 2, 3, N, N, 6, 7, 8], n1 = 7, n2 = 8
Output: 3
Explanation: LCA of 7 and 8 is 3.

Constraints:
1 ≤ size of binary tree, Node.data ≤ 105
All node values in root are unique.

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(n)

Company Tags
Flipkart    Accolite    Amazon  Microsoft   OYO Rooms
Snapdeal    MakeMyTrip  Payu    Google      Times Internet  Cisco
PayPal  Expedia     Twitter     American Express    NPCI

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;
        }
    }

    boolean exists(Node root, int val){

        if( root == null ){
            return false;
        }

        if( root.data == val ){
            return true;
        }

        return exists(root.left,val) || exists(root.right,val);

    }

    Node lca(Node root, int p, int q){

        if( root == null ){
            return null;
        }

        if( root.data == p || root.data == q ){
            return root;
        }


        boolean pLiesInLeft = exists(root.left,p);
        boolean qLiesInLeft = exists(root.right,q);

        if( pLiesInLeft && !qLiesInLeft ){
            return lca(root.left,p,q);
        }
        else if ( !pLiesInLeft && qLiesInLeft ) {
            return lca(root.right,p,q);
        }
        else{
            return root;
        }
    }

    // Method 2 ->
    Node lca2(Node root, int p , int q){

        if( root == null ){
            return null;
        }

        if( root.data == p || root.data == q ){
            return root;
        }

        Node l = lca2(root.left,p,q);
        Node r = lca2(root.right,p,q);

        if( l != null && r != null ){
            return root;
        }
        else{
            return ( l == null ) ? r : l;
        }
    }

    static void main() {

        lcaInBT tree = new lcaInBT();

        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        Node g = new Node(7);

        //          1
        //         / \
        //        2   3
        //       / \ / \
        //      4  5 6  7

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.left = f; c.right = g;

        int p = 4;
        int q = 5;
        Node ans = tree.lca(a,p,q);

        System.out.println(
                "Lowest Common Ancestor: " + ans.data
        );

        Node ans2 = tree.lca2(a,p,q);
        System.out.println(
                "Lowest Common Ancestor(Method 2): " + ans2.data
        );
    }
}
