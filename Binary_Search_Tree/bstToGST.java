package DSA_LoveBabbar.Binary_Search_Tree;

import java.util.ArrayList;

public class bstToGST {

    //  BST TO GREATER SUM TREE

    /*

    Given the root of a  BST with unique node values, transform it into greater sum tree where each node contains sum of all nodes greater than that node.

Examples:

Input: root = [11, 2, 29, 1, 7, 15, 40, N, N, N, N, N, N, 35, N]
Output: [119, 137, 75, 139, 130, 104, 0, N, N, N, N, N, N, 40, N]
Explanation: Every node is replaced with the sum of nodes greater than itself.
//          11                      119
//         / \                     /   \
//        2  29                  137   75
//       / \ / \        -->     /  \  /  \
//      1  7 15 40            139 130 104 0
//              /                        /
//             35                       40

Input: root = [2, 1, 6, N, N, 3, 7]
Output: [16, 18, 7, N, N, 13, 0]
Explanation: Every node is replaced with the sum of nodes greater than itself.
//          2                       16
//         / \                     /  \
//        1   6         -->       18   7
//           / \                      / \
//          3   7                    13  0

Constraints:
1 ≤ size of binary tree, Node.data ≤ 3*104

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(n)

Company Tags
Amazon  Microsoft

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;

        }
    }

    // Two important concepts ->

    // 1) Prefix Sum ==> 1 3 7 12 20 25(exclude itself) left->right
    // initially(0) (0+1) (1+3) (4+7) (11+12) (23+20) i.e. 0 1 4 11 23 43

    // 2) Suffix Sum ==> 1 3 7 12 20 25(exclude itself) right->left
    // (64+3) (57+7) (45+12) (25+20) (0+25) (0)initially i.e. 67 64 57 45 25 0

    public static void inorder(Node root, ArrayList<Node> arr){

        // Inorder logic
        if( root == null ){
            return;
        }

        inorder(root.left,arr);
        arr.add(root);
        inorder(root.right,arr);
    }

    public static void transformTree(Node root){

        ArrayList<Node> arr = new ArrayList<>();
//        inorder(root,arr);
        // For suffix sum, reversing order
//        Collections.reverse(arr);

        revInorder(root,arr);

        // Initially
        int sum = 0;
        for( int i = 0; i < arr.size(); i++ ){

            int val = arr.get(i).data;
            arr.get(i).data = sum;
//            sum = sum + val;
            sum += val;
        }
    }

    // We can avoid use of Collections to reverse the array
    // Simply by reversing the order of inorder
    // i.e. Left Root Right --> Right Root Left
    // logic as below

    public static void revInorder(Node root, ArrayList<Node> arr){

        if( root == null ){
            return;
        }

        revInorder(root.right,arr);
        arr.add(root);
        revInorder(root.left,arr);
    }

    // Method 2 -> (Better one)
    // i.e. without using any arraylist
    // simply using a single sum variable
    // Logic written as below

    static int sum;

    public static void revInorder2(Node root){

        if( root == null ){
            return;
        }

        // reverse inorder logic
        revInorder2(root.right);
        // Main logic
        int val = root.data;
        root.data = sum;
        sum += val;
        revInorder2(root.left);

    }

    public static Node convertGST(Node root){

        sum = 0; // Reset
        revInorder2(root);
        return root;
    }



    public static void display(Node root){

        if( root == null ){
            return;
        }

        display(root.left);
        System.out.print(root.data+" ");
        display(root.right);
    }

    static void main() {

        Node a = new Node(11);
        Node b = new Node(2);
        Node c = new Node(29);
        Node d = new Node(1);
        Node e = new Node(7);
        Node f = new Node(15);
        Node g = new Node(40);
        Node h = new Node(35);

        //          11                      119
        //         / \                     /   \
        //        2  29                  137   75
        //       / \ / \        -->     /  \  /  \
        //      1  7 15 40            139 130 104 0
        //              /                        /
        //             35                       40

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.left = f; c.right = g;
        g.left = h;

//        transformTree(a);
//        System.out.print("BST to Greater Sum Tree: ");
//        display(a);
//        System.out.println();

        convertGST(a);
        System.out.print("BST to Greater Sum Tree: ");
        display(a);
        System.out.println();

    }
}
