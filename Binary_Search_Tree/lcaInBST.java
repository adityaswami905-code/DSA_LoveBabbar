package DSA_LoveBabbar.Binary_Search_Tree;

public class lcaInBST {

    //  LOWEST COMMON FACTOR IN BST

    /*

    Given a Binary Search Tree (BST) with unique node values and two nodes n1 and n2 (n1 != n2), find their Lowest Common Ancestor (LCA).

The Lowest Common Ancestor (LCA) of two nodes is defined as the deepest node in the tree that has both n1 and n2 as descendants, where a node can be a descendant of itself.

Examples:

Input: root = [5, 4, 6, 3, N, N, 7, N, N, N, 8], n1->data = 7, n2->data = 8
Output: 7
Explanation: 7 is the lowest node that has both 7 and 8 as descendants.
//          5
//         / \
//        4   6
//       /     \
//      3       7
//               \
//                8

Input: root = [20, 8, 22, 4, 12, N, N, N, N, 10, 14], n1->data = 8, n2->data = 14
Output: 8
Explanation: 8 is the lowest node that has both 8 and 14 as descendants.
//          20
//         /  \
//        8   22
//       / \
//      4  12
//        /  \
//       10  14

Input: root = [2, 1, 3], n1->data = 1, n2->data = 3
Output: 2
Explanation: 2 is the lowest node that has both 1 and 3 as descendants.
//          2
//         / \
//        1   3

Constraints:
1 ≤ size of binary tree ≤ 105
1 ≤ Node.data, n1->data, n2->data ≤ 106

Expected Complexities
Time Complexity: O(h)
Auxiliary Space: O(1)

Company Tags
Flipkart    Accolite        Amazon      Microsoft
Samsung     MAQ Software    Synopsys    NPCI

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;

        }
    }

    public static Node findLCA(Node root, Node p, Node q){

        // if both p and q values are greater than the root value, then LCA will be in RST(Right Sub Tree)
        if( root.data < p.data && root.data < q.data ){
            return findLCA(root.right,p,q);

        }
        // if both p and q values are smaller than the root value, then LCA will be in LST(Left Sub Tree)
        else if( root.data > p.data && root.data > q.data ) {
            return findLCA(root.left,p,q);

        }
        // else LCA lies between p and q
        else{
            return root;
        }

    }

    static void main() {

        Node a = new Node(20);
        Node b = new Node(8);
        Node c = new Node(22);
        Node d = new Node(4);
        Node e = new Node(12);
        Node f = new Node(10);
        Node g = new Node(14);

        //          20
        //         /  \
        //        8   22
        //       / \
        //      4  12
        //        /  \
        //       10  14

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        e.left = f; e.right = g;

        Node p = b; // 8
        Node q = g; // 14
        Node ans = findLCA(a,p,q);
        System.out.println(
                "Lowest Common Ancestor in BST: " + ans.data
        );
    }
}
