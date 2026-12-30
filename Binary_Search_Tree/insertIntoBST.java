package DSA_LoveBabbar.Binary_Search_Tree;

public class insertIntoBST {

    //  INSERT INTO BINARY SEARCH TREE

    /*

    You are given the root node of a binary search tree (BST) and a value to insert into the tree. Return the root node of the BST after the insertion. It is guaranteed that the new value does not exist in the original BST.

Notice that there may exist multiple valid ways for the insertion, as long as the tree remains a BST after insertion. You can return any of them.


Example 1:
Input: root = [4,2,7,1,3], val = 5
Output: [4,2,7,1,3,5]
Explanation: Another accepted tree is:
//          5
//         / \
//        2   7
//       / \
//      1   3
//           \
//            4

Example 2:
Input: root = [40,20,60,10,30,50,70], val = 25
Output: [40,20,60,10,30,50,70,null,null,25]

Example 3:
Input: root = [4,2,7,1,3,null,null,null,null,null,null], val = 5
Output: [4,2,7,1,3,5]

Constraints:

The number of nodes in the tree will be in the range [0, 104].
-108 <= Node.val <= 108
All the values Node.val are unique.
-108 <= val <= 108
It's guaranteed that val does not exist in the original BST.

     */

    public static class TreeNode{

        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val){

            this.val = val;

        }
    }

    public static TreeNode insertInBST(TreeNode root, int val){

        // For empty BST
        if( root == null ){
            return new TreeNode(val);
        }

        // Void function
        attach(root,val);
        return root;
    }

    private static void attach(TreeNode root, int val) {

        // if the given value matches with the val of root then simply return
        if( root.val == val ){
            return;
        }
        else if( root.val < val ){
        // i.e. val is greater than the root value
        // Therefore traversing in RST(Right Sub Tree)
            if( root.right == null ){
                // if we reached to the leaf node or the node whose right is null
                // then insert the new node to the right of that root
                root.right = new TreeNode(val);
            }
            else{
                // Continue traversing in RST
                attach(root.right,val);
            }
        }
        else{
            // root.val > val
            // i.e. val is smaller than the root value
            // Therefore traversing in LST(Left Sub Tree)
            if( root.left == null ){
                // if we reached to the leaf node or the node whose left is null
                // then insert the new node to the left of that root
                root.left = new TreeNode(val);
            }
            else{
                // Continue traversing in LST
                attach(root.left,val);
            }
        }


    }

    // Method 2 (without using helper function i.e. void attach function

    public static TreeNode insert(TreeNode root, int val){

        if( root == null ){
            return new TreeNode(val);
        }

        if( root.val < val ){
            // Insertion in RST
            root.right = insert(root.right,val);
        }
        else{
            // root.val > val
            // i.e. insertion in LST
            root.left = insert(root.left,val);
        }

        // else
        // i.e. if root.val == val
        return root;
    }

    public static void display(TreeNode root){

        if( root == null ){
            return;
        }
        // preorder
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }

    static void main() {

        TreeNode a = new TreeNode(40);
        TreeNode b = new TreeNode(20);
        TreeNode c = new TreeNode(60);
        TreeNode d = new TreeNode(10);
        TreeNode e = new TreeNode(30);
        TreeNode f = new TreeNode(50);
        TreeNode g = new TreeNode(70);

        //          40
        //         /  \
        //        20  60
        //       / \  / \
        //      10 30 50 70

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.left = f; c.right = g;

        int val = 25;

        TreeNode ans = insertInBST(a,val);

        System.out.print(
                "BST after inserting a new node: "
        );
        display(ans);
        System.out.println();

//        int val2 = 15;
//        TreeNode ans2 = insert(a,val2);
//        System.out.print(
//                "BST after inserting a new node(Method-2): "
//        );
//        display(ans2);
//        System.out.println();


    }
}
