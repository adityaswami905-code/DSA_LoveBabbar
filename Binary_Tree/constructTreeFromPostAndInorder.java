package DSA_LoveBabbar.Binary_Tree;

public class constructTreeFromPostAndInorder {

    //  BINARY TREE FROM POSTORDER AND INORDER

    /*

    Given two arrays representing the inorder and postorder traversals of a binary tree, your task is to construct the binary tree and return its root.

The inorder and postorder traversals contain unique values.
Every value present in the postorder traversal is also found in the inorder traversal.

Examples:

Input: inorder[] = [4, 8, 2, 5, 1, 6, 3, 7], postorder[] = [8, 4, 5, 2, 6, 7, 3, 1]
Output: [1, 2, 3, 4, 5, 6, 7, N, 8]
Explanation: For the given inorder and postorder traversal of tree the resultant binary tree will be:
//          1
//         / \
//        2   3
//       / \ / \
//      4  5 6  7
//       \
//        8

Input: inorder[] = [9, 5, 2, 3, 4], postorder[] = [5, 9, 3, 4, 2]
Output: [2, 9, 4, N, 5, 3]
Explanation: The resultant binary tree will be:
//          2
//         / \
//        9   4
//         \ /
//         5 3

Constraints:
1 ≤ inorder.size() ≤ 103
0 ≤ inorder[i], postorder[i] ≤ 106
All elements of inorder are distinct.
All elements of postorder are distinct.
postorder.size() = inorder.size()

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(n)

Company Tags
Amazon  Microsoft Hike Adobe

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;

        }
    }

    public static Node buildTree(int[] inOrder, int[] postOrder){

        int n = inOrder.length;
        Node ans = build(0,n-1,0,n-1,inOrder,postOrder);
        return ans;

    }

    public static Node build(int postLo, int postHi, int inLo, int inHi, int[] inOrder, int[] postOrder){

        if( postLo > postHi || inLo > inHi ){
            return null;
        }

        Node root = new Node(postOrder[postHi]);
        int r = 0;

        for( int i = inLo; i <= inHi; i++ ){

            if( root.data == inOrder[i] ){
                r = i;
                break;
            }
        }

        int cnt = r-inLo;

        root.left = build(postLo,postLo+cnt-1,inLo,r-1,inOrder,postOrder);
        root.right = build(postLo+cnt,postHi-1,r+1,inHi,inOrder,postOrder);
        return root;

    }

    public static void display(Node root){

        if( root == null ){
            return;
        }

        System.out.print(root.data+ " ");
        display(root.left);
        display(root.right);

    }

    static void main() {

        int[] inOrder = {9, 5, 2, 3, 4};
        int[] postOrder = {5, 9, 3, 4, 2};
        Node output = buildTree(inOrder,postOrder);
        System.out.print("Output (preOrder): ");
        display(output);
        System.out.println();

    }


}
