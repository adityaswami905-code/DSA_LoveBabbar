package DSA_LoveBabbar.Binary_Tree;

public class invertBT {

    //  INVERT BINARY TREE (LeetCode)

    /*

    Given the root of a binary tree, invert the tree, and return its root.

Example 1:
Input: root = [4,2,7,1,3,6,9]
Output: [4,7,2,9,6,3,1]

Example 2:
Input: root = [2,1,3]
Output: [2,3,1]

Example 3:
Input: root = []
Output: []

Constraints:

The number of nodes in the tree is in the range [0, 100].
-100 <= Node.val <= 100

     */

    //  CONVERT TO MIRROR TREE (GFG)

    /*

    Given a binary tree, modify it so that it becomes its mirror. Mirror of a Binary Tree is obtained by interchanging left and right children of all non-leaf nodes.

Note : Changes should be done in-place and need not to return anything.

Examples:

Input: root = [1, 2, 3, N, N, 4]
Output: [1, 3, 2, N, 4]
Explanation:
In the inverted tree, every non-leaf node has its left and right child interchanged.

Input: root = [1, 2, 3, 4, 5]
Output: [1, 3, 2, N, N, 5, 4]
Explanation:
In the inverted tree, every non-leaf node has its left and right child interchanged.

Constraints:
1 ≤ size of binary tree ≤ 104
1 ≤ Node.data ≤ 105

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(n)

Company Tags
Paytm   VMWare  MorganStanley  Accolite    Amazon
Microsoft   Samsung     Snapdeal    OlaCabs    Walmart
GoldmanSachs   Adobe    Google  SAPLabs    Myntra   Belzabar    eBay    PropTiger

     */

    public static class TreeNode{

        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val){

            this.val = val;
        }
    }

    public TreeNode invertTree(TreeNode root){

        if( root == null ) return root;

        // Swap logic
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        invertTree(root.left);
        invertTree(root.right);
        return root;
    }

    static void main() {

        invertBT tree = new invertBT();

        TreeNode a = new TreeNode(4);
        TreeNode b = new TreeNode(2);
        TreeNode c = new TreeNode(7);
        TreeNode d = new TreeNode(1);
        TreeNode e = new TreeNode(3);
        TreeNode f = new TreeNode(6);
        TreeNode g = new TreeNode(9);

        //      4
        //     / \
        //    2   7
        //   / \ / \
        //  1  3 6  9

        a.left = b;a.right = c;
        b.left = d; b.right = e;
        c.left = f; c.right = g;

        System.out.print("Before inverting tree: ");
        display(a);
        System.out.println();
        System.out.print("After inverting tree: ");
        tree.invertTree(a);
        display(a);


    }

    public static void display(TreeNode root){

        if( root == null ) return;

        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }
}
