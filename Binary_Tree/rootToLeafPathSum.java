package DSA_LoveBabbar.Binary_Tree;

import com.sun.source.tree.Tree;

public class rootToLeafPathSum {

    //  PATH SUM

    /*

    Given the root of a binary tree and an integer targetSum, return true if the tree has a root-to-leaf path such that adding up all the values along the path equals targetSum.

A leaf is a node with no children.

Example 1:

Input: root = [5,4,8,11,null,13,4,7,2,null,null,null,1], targetSum = 22
Output: true
Explanation: The root-to-leaf path with the target sum is shown.

Example 2:

Input: root = [1,2,3], targetSum = 5
Output: false
Explanation: There are two root-to-leaf paths in the tree:
(1 --> 2): The sum is 3.
(1 --> 3): The sum is 4.
There is no root-to-leaf path with sum = 5.

Example 3:

Input: root = [], targetSum = 0
Output: false
Explanation: Since the tree is empty, there are no root-to-leaf paths.

Constraints:
The number of nodes in the tree is in the range [0, 5000].
-1000 <= Node.val <= 1000
-1000 <= targetSum <= 1000

     */

    public static class TreeNode{

        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val){

            this.val = val;
        }
    }

    public boolean isPathSum(TreeNode root, int targetSum){

        if( root == null ) return false;

        if( root.left == null && root.right == null ){

            if( targetSum == root.val ){
                return true;
            }
        }

        return isPathSum(root.left,targetSum - root.val) || isPathSum(root.right,targetSum - root.val);
    }

    static void main() {

        rootToLeafPathSum tree = new rootToLeafPathSum();

        TreeNode a = new TreeNode(5);
        TreeNode b = new TreeNode(4);
        TreeNode c = new TreeNode(8);
        TreeNode d = new TreeNode(11);
        TreeNode e = new TreeNode(13);
        TreeNode f = new TreeNode(4);
        TreeNode g = new TreeNode(7);
        TreeNode h = new TreeNode(2);
        TreeNode i = new TreeNode(1);

        //          5
        //         / \
        //        4   8
        //       / \ / \
        //      11 N 13 4
        //     /\   / \ /\
        //    7  2 N  N N 1

        a.left = b; a.right = c;
        b.left = d;
        c.left = e; c.right = f;
        d.left = g; d.right = h;
        f.right = i;

        int targetSum = 22;
        System.out.println("Does path from root to leaf exists? : " + tree.isPathSum(a,targetSum));
    }
}
