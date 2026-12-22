package DSA_LoveBabbar.Binary_Tree;

import java.util.ArrayList;

public class rootToLeafPaths{

    //  ROOT TO LEAF PATHS

    /*

    Given a Binary Tree, you need to find all the possible paths from the root node to all the leaf nodes of the binary tree.

Note: The paths should be returned such that paths from the left subtree of any node are listed first, followed by paths from the right subtree.

Examples:

Input: root = [1, 2, 3, 4, 5, N, N]
Output: [[1, 2, 4], [1, 2, 5], [1, 3]]
Explanation: All the possible paths from root node to leaf nodes are: 1 -> 2 -> 4, 1 -> 2 -> 5 and 1 -> 3

Input: root = [1, 2, 3]
Output: [[1, 2], [1, 3]]
Explanation: All the possible paths from root node to leaf nodes are: 1 -> 2 and 1 -> 3

Input: root = [10, 20, 30, 40, 60, N, N]
Output: [[10, 20, 40], [10, 20, 60], [10, 30]]
Explanation: All the possible paths from root node to leaf nodes are: 10 -> 20 -> 40, 10 -> 20 -> 60 and 10 -> 30

Constraints:
1 ≤ size of binary tree, Node.data ≤ 104

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(h)

Company Tags
Paytm   Amazon

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;
        }
    }

    public static ArrayList<ArrayList<Integer>> paths(Node root){

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> arr = new ArrayList<>();
        dfs(root,ans,arr);
        return ans;
    }

    private static void dfs(Node root, ArrayList<ArrayList<Integer>> ans, ArrayList<Integer> arr) {

        if( root == null ){
            return;
        }

        arr.add(root.data);

        if( root.left == null && root.right == null ){

            ArrayList<Integer> list = new ArrayList<>(arr);

            //      OR
            // ArrayList<Integer> list = new ArrayList<>(arr);
            // list.addAll(arr);
            ans.add(list);

        }

        dfs(root.left,ans,arr);
        dfs(root.right,ans,arr);
        // Backtracking
        arr.removeLast();
        //      OR
        //arr.remove(arr.size()-1);
    }

    static void main() {

        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);

        //      1
        //     / \
        //    2   3
        //   / \ / \
        //  4  5 N  N

        a.left = b; a.right = c;
        b.left = d; b.right = e;

        ArrayList<ArrayList<Integer>> output = paths(a);
        System.out.println("Root to leaf paths: " + output);
    }
}
