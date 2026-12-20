package DSA_LoveBabbar.Binary_Tree;

public class identicalTrees {

    //  IDENTICAL TREES (GFG)

    /*

    Given two binary trees with their root nodes r1 and r2, return true if both of them are identical, otherwise return false.
Note: Two trees are identical when they have the same data and the arrangement of the data is also same.

Examples:

Input: r1 = [1, 2, 3, 4], r2 = [1, 2, 3, 4]
Output: true
Explanation: Trees are identical.

Input: r1 = [1, 2, 3, 4], r2 = [1, 2, 3, N, N, 4]
Output: false
Explanation: Trees are not identical.

Constraints:
1 ≤ size of binary trees ≤ 105
1 ≤ Node.data ≤ 109

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(h)

Company Tags
Flipkart    Amazon  Microsoft

     */

    //  SAME TREE (leet code)

    /*

    Given the roots of two binary trees p and q, write a function to check if they are the same or not.

Two binary trees are considered the same if they are structurally identical, and the nodes have the same value.

Example 1:
Input: p = [1,2,3], q = [1,2,3]
Output: true

Example 2:
Input: p = [1,2], q = [1,null,2]
Output: false

Example 3:
Input: p = [1,2,1], q = [1,1,2]
Output: false

Constraints:
The number of nodes in both trees is in the range [0, 100].
-104 <= Node.val <= 104

     */

    public static class Node{

        int val;
        Node left;
        Node right;

        Node(int val){

            this.val = val;
        }
    }

    public static boolean isIdentical(Node r1, Node r2){

        if( r1 == null && r2 == null ) return true;
        if( r1 == null || r2 == null ) return false;
        if( r1.val != r2.val ) return false;
        return isIdentical(r1.left,r2.left) && isIdentical(r1.right,r2.right);

    }

    static void main() {

        // Tree with root r1
        Node r1 = new Node(1);
        Node r1a = new Node(2);
        Node r1b = new Node(3);
        Node r1c = new Node(4);

        //      1
        //     /  \
        //    2    3
        //   /
        //  4

        r1.left = r1a; r1.right = r1b;
        r1a.left = r1c;

        // Tree with root r2
        Node r2 = new Node(1);
        Node r2a = new Node(2);
        Node r2b = new Node(3);
        Node r2c = new Node(4);
        Node r2d = new Node(5);

        //      1
        //     /  \
        //    2    3
        //   /      \
        //  4        5

        r2.left = r2a; r2.right = r2b;
        r2a.left = r2c; r2a.right = r2d;

        System.out.print("Both tree are identical? : " + isIdentical(r1,r2));

    }
}
