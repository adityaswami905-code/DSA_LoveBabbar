package DSA_LoveBabbar.Binary_Search_Tree;

public class countBSTNodesInARange {

    //  COUNT BST NODES IN A RANGE

    /*

    Given a Binary Search Tree (BST) and a range l-h (inclusive), your task is to return the number of nodes in the BST whose value lie in the given range.

Examples :

Input: root[] = [10, 5, 50, 1, N, 40, 100], l = 5, h = 45
Output: 3
Explanation: There are three nodes in range [5, 45] =  5, 10 and 40.
//          10
//         /  \
//        5   50
//       /   /  \
//      1   40  100

Input: root[] = [10, 5, 50, 1, N, 40, 100], l = 10, h = 100
Output: 4
Explanation: There are four nodes in range [10, 100] = 10, 40, 50 and 100.
//          10
//         /  \
//        5   50
//       /   /  \
//      1   40  100

Input: root[] = [1, 2, 3], l = 23, h = 95
Output: 0
Explanation: There are no nodes in range [23, 95].
//          1
//         / \
//        2   3

Constraints:
1 ≤ l, h ≤ 105

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(h)

Company Tags
D-E-ShawGoogle

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;

        }
    }

    public static int getCount(Node root,int low, int high){

        if( root == null ){
            return 0;
        }

        // if low is greater than the root.data, then that means range value lies in right sub-tree
        if( low > root.data ){
            return getCount(root.right,low,high);

        }
        // And if the high is smaller than the root.data, then that means range value lies in left sub tree
        else if( high < root.data ){
            return getCount(root.left,low,high);

        }
        // else low and high both lies in LST and RST respectively
        else{
            // i.e. low <= root.data <= high
            return 1 + getCount(root.right,low,high) + getCount(root.left,low,high);
        }

    }

    static void main() {


        Node a = new Node(10);
        Node b = new Node(5);
        Node c = new Node(50);
        Node d = new Node(1);
        Node e = new Node(40);
        Node f = new Node(100);

        //          10
        //         /  \
        //        5   50
        //       /   /  \
        //      1   40  100

        a.left = b; a.right = c;
        b.left = d;
        c.left = e; c.right = f;

        int low = 10;
        int high = 100;
        int count = getCount(a,low,high);
        System.out.println(
                "Count of nodes in a BST within range: " + count
        );

    }
}
