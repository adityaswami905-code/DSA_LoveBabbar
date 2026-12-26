package DSA_LoveBabbar.Binary_Tree;

import java.util.ArrayList;

public class flattenBTToLL {

    //  FLATTEN BINARY TREE TO LINKED LIST

    /*

    Given a binary tree, flatten the tree into a Linked list:

The linked list should use the same Node class where the right child pointer points to the next node in the list and the left child pointer is always null.
The linked list nodes should be in the same order as a preorder traversal of the binary tree.
Examples:

Input: root[] = [1, 2, 5, 3, 4, 6]

Output: [1, 2, 3, 4, 5, 6]
Explanation: After flattening, the tree looks like:
     1
      \
       2
        \
         3
          \
           4
            \
             5
              \
               6
Here, left of each node points to NULL and right contains the next node in preorder.The inorder traversal of this flattened tree is 1 2 3 4 5 6.
Input: root[] = [1, 3, 4, 2, 5]

Output: [1, 3, 4, 2, 5]
Explanation: After flattening, the tree looks like:
     1
      \
       3
        \
         4
          \
           2
            \
             5
Here, left of each node points to NULL and right contains the next node in preorder.The inorder traversal of this flattened tree is 1 3 4 2 5.

Constraints:
1 ≤ size of binary tree, Node.data ≤ 105

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(1)

Company Tags
Microsoft

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;
        }
    }

    public static ArrayList<Node> flatten(Node root){

        if( root == null ){
            return null;
        }

        ArrayList<Node> arr = new ArrayList<>();
        dfs(root,arr);

        for( int i = 0; i < arr.size()-1; i++){

            Node a = arr.get(i);
            Node b = arr.get(i+1);

            a.right = b;
            a.left = null;

        }
        Node last = arr.getLast();
        last.left = null;
        last.right = null;

        return arr;
    }

    public static void dfs(Node root,ArrayList<Node> arr){

        if( root == null ){
            return;
        }

        arr.add(root);
        dfs(root.left,arr);
        dfs(root.right,arr);
    }

    static void main() {

        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(5);
        Node d = new Node(3);
        Node e = new Node(4);
        Node f = new Node(6);

        //                              1
        //                               \
        //                                2
        //          1                      \
        //         / \                      3
        //        2   5     => (Flatten)     \
        //       / \ / \                      4
        //      3  4 N  6                      \
        //                                      5
        //                                       \
        //                                        6

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.right = f;

        System.out.print(
                "Flatten Binary Tree To Linked List: "
        );
        ArrayList<Node> ans = flatten(a);

        for (Node i : ans) {
            System.out.print(i.data + "->");
        }
        System.out.println("Null");

    }
}
