package DSA_LoveBabbar.Binary_Tree;

public class constructTreeFromPreAndInorder {

    //  CONSTRUCT TREE FROM PREORDER & INORDER

    /*

    Given two arrays representing the inorder and preorder traversals of a binary tree, construct the binary tree and return its root.

Note: The inorder and preorder traversals contain unique values, and every value present in the preorder traversal is also found in the inorder traversal.

Examples:

Input: inorder[] = [3, 1, 4, 0, 5, 2], preorder[] = [0, 1, 3, 4, 2, 5]
Output: [0, 1, 2, 3, 4, 5]
Explanation: The tree will look like
//           0
//          / \
//         1   2
//        / \ /
//       3  4 5

Input: inorder[] = [2, 5, 4, 1, 3], preorder[] = [1, 4, 5, 2, 3]
Output: [1, 4, 3, 5, N, N, N, 2]
Explanation: The tree will look like
//          1
//         / \
//        4   3
//       /
//      5
//     /
//    2

Constraints:
1 <= preorder.length <= 3000
inorder.length == preorder.length
-3000 <= preorder[i], inorder[i] <= 3000
preorder and inorder consist of unique values.
Each value of inorder also appears in preorder.
preorder is guaranteed to be the preorder traversal of the tree.
inorder is guaranteed to be the inorder traversal of the tree.

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(n)

Company Tags
Accolite    Amazon  Microsoft

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;

        }
    }

    public static Node buildTree(int[] preOrder, int[] inOrder){

        // kisi bhi given array ka size nikal sakte hai, kyun ki do ki length same hogi
        int n = preOrder.length;

        Node ans = build(0,n-1,0,n-1,preOrder,inOrder);
        return ans;

    }

    public static Node build(int preLo, int preHi, int inLo, int inHi, int[] preOrder,int[] inOrder){

        // Base case
        if( preLo > preHi || inLo > inHi ){
            return null;
        }

        // AS we know preorder follows ROOT LEFT RIGHT order
        // therefore fist element of the preorder will be the root
        Node root = new Node(preOrder[preLo]);

        // initially value of r is 0,
        // r will be the index of root val containing in inorder
        // which follows LEFT ROOT RIGHT order
        int r = 0;

        // until we will find root
        for( int i = inLo; i <= inHi; i++ ){

            if( root.data == inOrder[i]){
                // we found root in inorder
                // therefore
                r = i;
                break;
            }

        }
        // Count gives the idea of number of element in LST(Left Sub Tree)
        // from that we also be familiar with the RST(Right Sub Tree)
        int cnt = r-inLo;

        // Now remaining problem will be solved by the magic(i.e. recursion)
        root.left = build(preLo+1,preLo+cnt,inLo,r-1,preOrder,inOrder);
        root.right = build(preLo+cnt+1,preHi,r+1,inHi,preOrder,inOrder);
        return root;

    }

    public static void display(Node root){

        if( root == null ){
            return;
        }

        display(root.left);
        display(root.right);
        System.out.print(root.data + " ");

    }

    static void main() {

        // There must be at least two order two construct a tree
        // i.e. preorder and inorder || postOrder and inorder
        // and inorder is the mandatory one
        // It is not possible to construct the tree from preorder and postorder

        int[] preOrder = {1, 4, 5, 2, 3};
        int[] inOrder = {2, 5, 4, 1, 3};
        Node output = buildTree(preOrder,inOrder);
        System.out.print("postOrder: ");
        display(output);
        System.out.println();


    }
}
