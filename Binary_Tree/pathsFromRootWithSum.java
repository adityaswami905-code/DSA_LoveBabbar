package DSA_LoveBabbar.Binary_Tree;

import java.util.ArrayList;

public class pathsFromRootWithSum {

    //  PATHS FROM ROOT WITH SUM

    /*

    Given a binary tree and an integer s, print all paths starting from the root such that the sum of the node values along each path equals s.

A path does not necessarily have to end at a leaf node.

Examples:

Input : s = 8, root[] = [1, 20, 3, N, N, 4, 15, 6, N, N, N, N, N]
Output : [[1, 3, 4]]
Explanation : Sum of path 1, 3, 4 = 8.
//          1
//         / \
//        20  3
//           / \
//          4  15
//         /
//        6

Input : s = 38, root[] = [10, 28, 13, N, N, 14, 15, 21, 22, 23, 24, N, N, N, N, N, N, N, N]
Output : [[10, 28], [10, 13, 15]]
Explanation : Sum of path 10, 28 = 38 and Sum of path 10, 13, 15 = 38.
//          10
//         /  \
//        28  13
//           /  \
//          14  15
//         /\   /\
//       21 22 23 24

Constraints :
1 ≤ n ≤ 2*103, where n is the number of nodes in the binary tree
-103 ≤ s ≤ 103
-103 ≤ Node.value ≤ 103

Expected Complexities
Time Complexity: O(n^2)
Auxiliary Space: O(n)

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

    public static ArrayList<ArrayList<Integer>> printPaths(Node root, int sum){

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> arr = new ArrayList<>();
        dfs(root,ans,arr,sum);
        return ans;

    }

    public static void dfs(Node root, ArrayList<ArrayList<Integer>> ans, ArrayList<Integer> arr, int sum){

        // If root != null
        arr.add(root.data);

        // Check whether the sum match with the root.data, if yes then add into answer array
        if( sum == root.data ){
            ans.add(new ArrayList<>(arr));
        }

        // Searching on the children
        if( root.left != null ){
            dfs(root.left,ans,arr,sum- root.data);
        }

        if( root.right != null ){
            dfs(root.right,ans,arr,sum-root.data);
        }

        // Backtracking
        arr.removeLast();

    }

    static void main() {

        Node a = new Node(10);
        Node b = new Node(28);
        Node c = new Node(13);
        Node d = new Node(14);
        Node e = new Node(15);
        Node f = new Node(21);
        Node g = new Node(22);
        Node h = new Node(23);
        Node i = new Node(24);

        //          10
        //         /  \
        //        28  13
        //           /  \
        //          14  15
        //         /\   /\
        //       21 22 23 24

        a.left = b; a.right = c;
        c.left = d; c.right = e;
        d.left = f; d.right = g;
        e.left = h; e.right = i;

        int sum = 38;
        ArrayList<ArrayList<Integer>> output = printPaths(a,sum);
        System.out.println(
                "Paths from root with sum " + sum +": " + output
        );
    }
}
