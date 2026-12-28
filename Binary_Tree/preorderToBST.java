package DSA_LoveBabbar.Binary_Tree;

import java.util.Arrays;

public class preorderToBST {

    //  PREORDER TO BST

    /*

    Given an array pre[] representing the preorder traversal of a Binary Search Tree. Construct the corresponding BST and return its root.

Note: All node values are distinct.

Examples:

Input: pre[] = [40, 30, 35, 80, 100]
Output: [40, 30, 80, N, 35, N, 100]
Explanation: The corresponding BST is:
//          40
//         /  \
//        30  80
//          \   \
//          35  100

Input: pre[] = [10, 5, 1, 7, 40, 50]
Output: [10, 5, 40, 1, 7, N, 50]
Explanation: The corresponding BST is:
//          10
//         /  \
//        5   40
//       / \    \
//      1  7    50

Constraints:
1 ≤ n ≤ 103, n is the size of pre
1 ≤ pre[i] ≤ 104

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(h)

Company Tags
Flipkart    Amazon  Linkedin

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;

        }
    }

//    BST (Binary Search Tree)
//    A Binary Search Tree (BST) is a type of binary tree data structure in which each node contains a unique key and satisfies a specific ordering property:
//
//    All nodes in the left subtree of a node contain values strictly less than the node’s value.
//    All nodes in the right subtree of a node contain values strictly greater than the node’s value.
//    This structure enables efficient operations for searching, insertion, and deletion of elements, especially when the tree remains balanced.
//
//    Key Properties
//    Unique ordering of elements means duplicates are usually not allowed.
//    Inorder traversal of a BST gives sorted order of elements.
//    Average height: O(log n) (for balanced BST).
//    Worst case height: O(n) (when tree is skewed or forms a line).

    public static Node preToBST(int[] pre){

        int n = pre.length;
        int[] arr = Arrays.copyOf(pre,n);
        Arrays.sort(arr);
        int[] in = arr;

        Node ans = build(0,n-1,0,n-1,pre,in);
        return ans;

    }

    public static Node build(int preLo, int preHi, int inLo, int inHi, int[] pre, int[] in){

        if( preLo > preHi || inLo > inHi ){
            return null;
        }

        Node root = new Node(pre[preLo]);
        int r = 0;

        for( int i = inLo; i <= inHi; i++ ){

            if( root.data == in[i] ){
                r = i;
                break;
            }
        }

        int cnt = r - inLo;

        root.left = build(preLo+1,preLo+cnt+1,inLo,r-1,pre,in);
        root.right = build(preLo+cnt+1,preHi,r+1,inHi,pre,in);
        return root;

    }

    public static void display(Node root){

        if( root == null ){
            return;
        }

        System.out.print(root.data+" ");
        display(root.left);
        display(root.right);

    }

    static void main() {

        int[] pre = {10, 5, 1, 7, 40, 50};
        Node output = preToBST(pre);
        System.out.print("Preorder to BST (preorder): ");
        display(output);
        System.out.println();
    }
}
