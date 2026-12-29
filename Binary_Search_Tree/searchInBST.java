package DSA_LoveBabbar.Binary_Search_Tree;

public class searchInBST {

    //  SEARCH IN BST

    /*

    Given a Binary Search Tree and a node value key, return true if the node with value key is present in the BST; otherwise, return false.

Examples:

Input: root = [6, 2, 8, N, N, 7, 9], key = 8
Output: true
Explanation: 8 is present in the BST as right child of root.
//          6
//         / \
//        2   8
//           / \
//          7   9

Input: root = [16, 12, 18, 10, N, 17, 19], key = 14
Output: false
Explanation: 14 is not present in the BST
//          16
//         /  \
//        12  18
//        /  /  \
//       10 17  19

Constraints:
1 ≤ number of nodes ≤ 3*104
1 ≤ node->data, key ≤ 109

Expected Complexities
Time Complexity: O(h)
Auxiliary Space: O(1)

Company Tags
Linkedin

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;

        }
    }

    public static boolean search(Node root, int key){


        if( root == null ){
            return false;
        }
        // i.e. key not found

        // And if initially, given key match with the root data then return true
        if( root.data == key ){
            return true;
        }
        // Search in LST
        else if( root.data > key ){
            return search(root.left,key);

        }
        // Search in RST
        else{
            return search(root.right,key);

        }


    }

    static void main() {

        Node a = new Node(6);
        Node b = new Node(2);
        Node c = new Node(8);
        Node d = new Node(7);
        Node e = new Node(9);

        //          6
        //         / \
        //        2   8
        //           / \
        //          7   9

        a.left = b; a.right = c;
        c.left = d; c.right = e;

        int key = 8;
        boolean ans = search(a,key);
        System.out.println(
                "Key Found In BST: " + ans
        );
    }
}
