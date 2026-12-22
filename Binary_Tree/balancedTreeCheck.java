package DSA_LoveBabbar.Binary_Tree;

public class balancedTreeCheck {

    //  BALANCED TREE CHECK

    /*

    Given the root of a binary tree, determine if it is height-balanced or not.

Note: A binary tree is considered height-balanced if the absolute difference in heights of the left and right subtrees is at most 1 for every node in the tree.

Examples:

Input: root = [10, 20, 30, 40, 60]
Output: true
Explanation: The height difference between the left and right subtrees at all nodes is at most 1. Hence, the tree is balanced.

Input: root = [1, 2, 3, 4, N, N, N, 5]
Output: false
Explanation: The height difference between the left and right subtrees at node 2 is 2, which exceeds 1. Hence, the tree is not balanced.

Constraints:
1 ≤ size of binary tree, Node.data ≤ 105

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(h)

Company Tags
Amazon  Microsoft   Walmart

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;
        }
    }

    public int levels(Node root){

        if( root == null ){
            return 0;
        }

        return 1 + Math.max(levels(root.left),levels(root.right));
    }

    public boolean isBalanced(Node root){

        if( root == null){
            return true;
        }

        int leftLevels = levels(root.left);
        int rightLevels = levels(root.right);
        if( Math.abs(leftLevels - rightLevels) > 1 ){
            return false;
        }

        return isBalanced(root.left) && isBalanced(root.right);

    }

    // The above approach was of Dual Recursion
    // Which takes 0(n^2) time complexity
    // But we can solve this problem in single recursion using DP(Dynamic Programming)
    // Logic written as below

    public static boolean flag;

    public int levels2(Node root){

        if( root == null ) return 0;
        int leftLevels = levels2(root.left);
        int rightLevels = levels2(root.right);
        // Adding flag while checking the condition of balanced binary tree
        if( Math.abs(leftLevels - rightLevels) > 1 ) flag = false;

        return 1 + Math.max(leftLevels,rightLevels);
    }

    public boolean isBalanced2(Node root){

        if( root == null ) return true;
        flag = true;
        levels2(root);
        return flag;
    }

    static void main() {

        balancedTreeCheck tree = new balancedTreeCheck();

        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);

        //       1
        //      / \
        //     2   3
        //    /
        //   4
        //  /
        // 5

        a.left = b; a.right = c;
        b.left = d;
        d.left = e;

        System.out.println("Balanced tree: " + tree.isBalanced(a) );
        System.out.println("Balanced tree(using DP): " + tree.isBalanced2(a));
    }
}
