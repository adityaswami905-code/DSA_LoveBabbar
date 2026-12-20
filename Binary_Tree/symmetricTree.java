package DSA_LoveBabbar.Binary_Tree;

public class symmetricTree {

    //  SYMMETRIC TREE

    /*

    Given  a root of binary tree, check whether it is symmetric, i.e., whether the tree is a mirror image of itself.

Note: A binary tree is symmetric if the left subtree is a mirror reflection of the right subtree.

Examples:

Input: root = [10, 5, 5, 2, N, N, 2]
Output: true
Explanation: As the left and right half of the above tree is mirror image, the tree is symmetric.

Input: root = [8, 4, 4, N, 6, N, 6]
Output: false
Explanation:  As the left and right half of the above tree is not the mirror image, the tree is not symmetric.

Constraints:
0 ≤ size of binary tree ≤ 2000
1 ≤ Node.data ≤ 100

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(h)

Company Tags
Amazon  Microsoft

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;
        }
    }

    public boolean isMirror(Node p,Node q){

        // both nodes are null
        if( p == null && q == null ){
            return true;
        }

        // only one node is null
        if( p == null || q == null ){
            return false;
        }

        // Values must be equal
        if( p.data != q.data ){
            return false;
        }

        // Compare opposite children
        return isMirror(p.left,q.right) && isMirror(p.right,q.left);

    }

    public boolean isSymmetric(Node root){

        // Empty tree is symmetric
        if( root == null ){
            return true;
        }

        return isMirror(root.left,root.right);
    }

    static void main() {

        symmetricTree tree = new symmetricTree();

        Node a = new Node(10);
        Node b = new Node(5);
        Node c = new Node(5);
        Node d = new Node(2);
        Node e = new Node(2);

        //      10
        //     /  \
        //    5    5
        //   / \  / \
        //  2  N N   2

        a.left = b; a.right = c;
        b.left = d;
        c.right = e;

        System.out.println("Given tree is symmetric? : " + tree.isSymmetric(a) );
    }
}
