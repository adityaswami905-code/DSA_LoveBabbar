package DSA_LoveBabbar.Binary_Tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;

public class treeBoundaryTraversal {

    //  TREE BOUNDARY TRAVERSAL

    /*

    Given a root of a Binary Tree, return its boundary traversal in the following order:

Left Boundary: The root (if it is not a leaf), followed by the non-leaf nodes on the path that starts at the left child of the root and moves down, preferring the left child over the right.
Leaf Nodes: All leaf nodes from left to right, covering every leaf in the tree.
Reverse Right Boundary: The non-leaf nodes on the path that starts at the right child of the root and moves down, preferring the right child over the left, added in reverse order.
Note: The root is included once, leaves are added separately to avoid repetition, and the right boundary follows traversal preference not the path from the rightmost leaf.

Examples:

Input: root = [1, 2, 3, 4, 5, 6, 7, N, N, 8, 9]
Output: [1, 2, 4, 8, 9, 6, 7, 3]
Explanation:
Root: [1]
Left boundary: [2]
Leaf nodes: [4, 8, 9, 6, 7]
Right boundary: [3]
Final traversal: [1, 2, 4, 8, 9, 6, 7, 3].

Input: root = [1, N, 2, N, 3, N, 4]
Output: [1, 4, 3, 2]
Explanation:
Root: [1]
Left boundary: [] (as there is no left subtree)
Leaf nodes: [4]
Right boundary: [3, 2] (in reverse order)
Final traversal: [1, 4, 3, 2]

Constraints:
1 ≤ size of binary tree, Node.data ≤ 105

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(h)

Company Tags
Flipkart    Morgan Stanley      Accolite    Amazon  Microsoft   OYO Rooms
Samsung     Snapdeal    FactSet     Hike    Payu    Kritikal Solutions

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;
        }
    }

    public static ArrayList<Integer> boundaryTraversal(Node root){

        ArrayList<Integer> ans = new ArrayList<>();

        ans.add(root.data);
        if( root.left == null && root.right == null ){
            return ans;
        }

        leftBoundary(root.left,ans);
        leafNodes(root,ans);
        rightBoundary(root.right,ans);
        return ans;
    }

    private static void leftBoundary(Node root, ArrayList<Integer> ans) {

        if( root == null ){
            return;
        }

        if( root.left == null && root.right == null ){
            return;
        }
        ans.add(root.data);
        if( root.left != null ){
            leftBoundary(root.left,ans);
        }
        else{
            leftBoundary(root.right,ans);
        }
    }

    private static void leafNodes(Node root, ArrayList<Integer> ans) {

        if( root == null ){
            return;
        }

        if( root.left == null && root.right == null ){
            ans.add(root.data);
        }

        leafNodes(root.left,ans);
        leafNodes(root.right,ans);

    }

    public static void rightBoundary(Node root, ArrayList<Integer> ans){

        if( root == null ){
            return;
        }

        if( root.left == null && root.right == null ){
            return;
        }

        if( root.right != null ){
            rightBoundary(root.right,ans);
        }
        else{
            rightBoundary(root.left,ans);
        }
        ans.add(root.data);
    }


    // Iterative Approach ->

    /*

    public static void leftBoundary(Node root, ArrayList<Integer> ans){

        while( root != null ){

            if( root.left == null && root.right == null ){
                return;
            }

            if( root.left != null ){
                ans.add(root.data);
                root = root.left;
            }
            else{
                ans.add(root.data);
                root = root.right;
            }
        }
    }

    public static void leafNodes(Node root, ArrayList<Integer> ans){

        if( root == null ){
            return;
        }

        if( root.left == null && root.right == null ){
            ans.add(root.data);
        }

        leafNodes(root.left,ans);
        leafNodes(root.right,ans);

    }

    public static void rightBoundary(Node root, ArrayList<Integer> ans){

        ArrayList<Integer> arr = new ArrayList<>();

        while( root != null ){

            if( root.left == null && root.right == null ){
                return;
            }

            if( root.right != null ){
                arr.add(root.data);
                root = root.right;
            }
            else{
                arr.add(root.data);
                root = root.left;
            }

            for( int i = arr.size()-1; i >= 0; i--){
                ans.add(arr.get(i));
            }
        }

        // Also we can write using stack due to its LIFO order

        /*

        Deque<Integer> st = new ArrayDeque<>();

        while( root != null ){

            if( root.left == null && root.right == null ){
                return;
            }

            if( root.right != null ){
                st.push(root.data);
                root = root.right;
            }
            else{
                st.push(root.data);
                root = root.left;
            }

            while( !st.isEmpty() ){

                ans.add(st.pop());
            }
        }

         */

    static void main() {

        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        Node g = new Node(7);
        Node h = new Node(8);
        Node i = new Node(9);

        //          1
        //         / \
        //        2   3
        //       / \ / \
        //      4  5 6  7
        //        / \
        //       8   9

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.left = f; c.right = g;
        e.left = h; e.right = i;

        System.out.print("Boundary Traversal: ");
        ArrayList<Integer> output = boundaryTraversal(a);
        System.out.println(output);
    }
}
