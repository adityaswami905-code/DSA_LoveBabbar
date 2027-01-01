package DSA_LoveBabbar.Binary_Search_Tree;

public class checkForBST {

    //  CHECK FOR BST

    /*

    Given a binary tree, check whether it is a Binary Search Tree (BST) or not. A binary tree is considered a BST if it satisfies the following properties:
All nodes in the left subtree of a node have values less than the node's value.
All nodes in the right subtree of a node have values greater than the node's value.
Both the left and right subtrees are also Binary Search Trees.
Return true if the given binary tree is a BST; otherwise, return false.
Examples:

Input: root = [2, 1, 3, N, N, N, 5]
Output: true
Explanation: The left subtree of every node contains smaller data and right subtree of every node contains greater data. Hence, the tree is a BST.
//          2
//         / \
/         1   3
//             \
//              5

Input: root = [2, N, 7, N, 6, N, 9]
Output: false
Explanation: Since the node to the right of node with data 7 has lesser value 6, hence it is not a valid BST.
//          2
//           \
//            7
//             \
//              6
//               \
//                9

Input: root = [10, 5, 20, N, N, 9, 25]
Output: false
Explanation: The node with data 9 present in the right subtree has lesser key value than root node 10.
//          10
//         /  \
//        5   20
//           /  \
//          9   25


Constraints:
1 ≤ size of binary tree ≤ 105
1 ≤ Node.data ≤ 109

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(h)

Company Tags
VMWare      Flipkart    Accolite    Amazon                  Microsoft
OYO Rooms   Samsung     Snapdeal    FactSet                 Hike
MakeMyTrip  Ola Cabs    Walmart     Goldman Sachs           MAQ Software
Adobe       Linkedin    Qualcomm    Boomerang Commerce      GreyOrange
Wooker      NPCI

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;

        }
    }

    public static class Pair{


        //Sometime some test cases gives error while using int,
        // so convert it into long for correct one
        int max;
        int min;

        Pair(int max, int min){

            this.max = max;
            this.min = min;

        }
    }

    static boolean flag;

    public static boolean isBST(Node root){

        flag = true; // Initially
        minMax(root);
        return flag;

    }

    public static Pair minMax(Node root){

        // Base Case
        if( root == null ){
            return new Pair(Integer.MIN_VALUE,Integer.MAX_VALUE);
        }
        // Min and max from left sub tree
        Pair lst = minMax(root.left);
        // min and max from right sub tree
        Pair rst = minMax(root.right);

        // max from rst, lst and root
        int max = Math.max(root.data, Math.max(lst.max, rst.max));
        // min from rst, lst and root
        int min = Math.min(root.data, Math.min(lst.min, rst.min));

        // Check for BST
        if( lst.max >= root.data || rst.min <= root.data ){
            flag = false;
        }

        return new Pair(max,min);

    }

    static void main() {

        Node a = new Node(10);
        Node b = new Node(5);
        Node c = new Node(20);
        Node d = new Node(9);
        Node e = new Node(25);

        //          10
        //         /  \
        //        5   20
        //           /  \
        //          9   25

        a.left = b; a.right = c;
        c.left = d; c.right = e;


        boolean ans = isBST(a);
        System.out.println(
                "Tree is BST: " + ans
        );
    }
}
