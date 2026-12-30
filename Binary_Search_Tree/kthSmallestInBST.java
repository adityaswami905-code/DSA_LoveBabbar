package DSA_LoveBabbar.Binary_Search_Tree;

import java.util.ArrayList;

public class kthSmallestInBST {

    //  KTH SMALLEST ELEMENT IN BST

    /*

    Given the root of a BST and an integer k, find the kth smallest element in the BST. If there is no kth smallest element present then return -1.

Examples:

Input: root = [20, 8, 22, 4, 12, N, N, N, N, 10, 14], k = 3
Output: 10
Explanation: 10 is the 3rd smallest element in the BST.
//         20
//        /  \
//       8   22
//      /\
//     4 12
//      /  \
//      10 14


Input: root = [2, 1, 3], k = 5
Output: -1
Explanation: There is no 5th smallest element in the BST as the size of BST is 3.
//          2
//         /
//        1
//         \
//          3

Constraints:
1 ≤ size of binary tree, Node.data ≤ 104

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(h)

Company Tags
Accolite    Amazon  Google

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;

        }
    }

    public static int kthSmallest(Node root, int k){

        ArrayList<Integer> arr =new ArrayList<>();
        inorder(root,arr);

        // If k is greater than the size of an inorder arr, then simply return -1
        if( arr.size() < k ){
            return -1;
        }
        // as k is 1-based indexing and our arr is 0 based indexing due to which k-1
        return arr.get(k-1);
    }

    private static void inorder(Node root, ArrayList<Integer> arr) {

        //Base case
        if( root == null ){
            return;
        }

        // inorder logic
        inorder(root.left,arr);
        arr.add(root.data);
        inorder(root.right,arr);

    }

    static void main() {

        Node a = new Node(20);
        Node b = new Node(8);
        Node c = new Node(22);
        Node d = new Node(4);
        Node e = new Node(12);
        Node f = new Node(10);
        Node g = new Node(14);

        //         20
        //        /  \
        //       8   22
        //      /\
        //     4 12
        //      /  \
        //      10 14

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        e.left = f; e.right = g;

        int k = 3;
        int ans = kthSmallest(a,k);
        System.out.println(
                "Kth smallest element in BST : " + ans
        );

    }
}
