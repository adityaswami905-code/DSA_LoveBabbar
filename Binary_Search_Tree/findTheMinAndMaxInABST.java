package DSA_LoveBabbar.Binary_Search_Tree;

public class findTheMinAndMaxInABST {

    //  FIND THE MINIMUM AND MAXIMUM ELEMENT IN BST

    /*

    BST (Binary Search Tree)

    A Binary Search Tree (BST) is a type of binary tree data structure in which each node contains a unique key and satisfies a specific ordering property:

    All nodes in the left subtree of a node contain values strictly less than the node’s value.
    All nodes in the right subtree of a node contain values strictly greater than the node’s value.
    This structure enables efficient operations for searching, insertion, and deletion of elements, especially when the tree remains balanced.

    Key Properties
    Unique ordering of elements means duplicates are usually not allowed.
    Inorder traversal of a BST gives sorted order of elements.    Average height: O(log n) (for balanced BST).
    Worst case height: O(n) (when tree is skewed or forms a line).

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;

        }
    }

    // Minimum element in a BST
    public static int minValue(Node root){

        // Create a temporary node
        Node temp = root;

        // Move left in BST until you get the smallest value i.e. leftmost value of LST(Left Sub Tree)
        while( temp.left != null ){
            temp = temp.left;
        }
        // Finally return the minimum element
        return temp.data;
    }

    // Maximum element in a BST
    public static int maxValue(Node root){

        // Create a temporary node
        Node temp = root;

        // Move right in BST until you get the largest value i.e. rightmost value of the RST(Right Sub Tree)
        while( temp.right != null ){
            temp = temp.right;
        }
        // Finally return the maximum element
        return temp.data;
    }

    static void main() {

        Node a = new Node(5);
        Node b = new Node(4);
        Node c = new Node(6);
        Node d = new Node(3);
        Node e = new Node(7);
        Node f = new Node(1);

        //          5
        //         / \
        //        4   6
        //       /     \
        //      3       7
        //     /
        //    1

        a.left = b; a.right = c;
        b.left = d;
        c.right = e;
        d.left = f;

        int min = minValue(a);
        int max = maxValue(a);
        System.out.println(
                "Maximum element in a BST: " + max
        );
        System.out.println(
                "Minimum element in a BST: " + min
        );

    }
}
