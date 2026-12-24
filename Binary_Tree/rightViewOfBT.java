package DSA_LoveBabbar.Binary_Tree;

import java.util.ArrayList;
import java.util.List;

public class rightViewOfBT {

    //  BINARY TREE RIGHT SIDE VIEW

    /*

    Given the root of a binary tree, imagine yourself standing on the right side of it, return the values of the nodes you can see ordered from top to bottom.

Example 1:
Input: root = [1,2,3,null,5,null,4]
Output: [1,3,4]

Example 2:
Input: root = [1,2,3,4,null,null,null,5]
Output: [1,3,4,5]

Example 3:
Input: root = [1,null,3]
Output: [1,3]

Example 4:
Input: root = []
Output: []

Constraints:
The number of nodes in the tree is in the range [0, 100].
-100 <= Node.val <= 100

     */

    public static class TreeNode{

        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val){

            this.val = val;

        }
    }

    public static List<Integer> rightView(TreeNode root){

        List<Integer> ans = new ArrayList<>();
        view(root,0,ans);
        return ans;
    }

    // preorder logic with level constraints
    private static void view(TreeNode root, int level, List<Integer> ans) {

        if( root == null ){
            return;
        }

        if( level >= ans.size() ){
            ans.add(root.val);
        }
        else{
            ans.set(level, root.val);
        }

        view(root.left,level+1,ans);
        view(root.right,level+1,ans);
    }

    static void main() {

        TreeNode a = new TreeNode(1);
        TreeNode b = new TreeNode(2);
        TreeNode c = new TreeNode(3);
        TreeNode d = new TreeNode(5);
        TreeNode e = new TreeNode(4);

        //          1
        //         / \
        //        2   3             <- Right View
        //       / \ / \
        //      N  5 N  4

        a.left = b; a.right = c;
        b.right = d;
        c.right = e;

        System.out.println(
                "Right view of binary tree: " + rightView(a)
        );
    }
}
