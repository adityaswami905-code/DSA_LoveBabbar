package DSA_LoveBabbar.Binary_Tree;

public class diameterOfBinaryTree {

    //  DIAMETER OF BINARY TREE

    /*

    Given the root of a binary tree, find the diameter of the binary tree. The diameter of a binary tree is defined as the number of edges on the longest path between any two nodes. Note that this path may or may not pass through the root of the tree.

Examples:

Input: root = [1, 2, N, 3, 4]
Output: 2
Explanation: The longest path has 2 edges (node 3 -> node 2 -> node 4).

Input: root = [5, 8, 6, 3, 7, 9, N]
Output: 4
Explanation: The longest path has 4 edges (node 3 -> node 8 -> node 5 -> node 6 -> node 9).

Constraints:
1 ≤ size of binary tree ≤ 103
0 ≤ Node.data ≤ 105

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(h)

Company Tags
Amazon  Microsoft   OYORooms    NPCI

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;
        }
    }

    public static int max;

    public static int diameter(Node root){

        if( root == null ) return 0;
        levels(root);
        return max;
    }

    public static int levels(Node root){

        if( root == null ) return 0;

        int leftLevels = levels(root.left);
        int rightLevels = levels(root.right);
        max = Math.max(max,(leftLevels+rightLevels));

        return 1 + Math.max(leftLevels,rightLevels);
    }

    static void main() {

        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);

        //      1
        //     / \
        //    2   N
        //   / \
        //  3   4

        a.left = b;
        b.left = c; b.right = d;

        int ans = diameter(a);
        System.out.println(
                "Diameter of binary tree: " + ans
        );
    }
}
