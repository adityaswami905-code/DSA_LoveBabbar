package DSA_LoveBabbar.Binary_Tree;

import java.util.*;

public class zigzagTreeTraversal {

    //  ZIGZAG TREE TRAVERSAL (gfg)

    /*

    Given the root of a binary tree. Find the zig-zag level order traversal of the binary tree.
Note: In zig zag traversal we traverse the nodes from left to right for odd-numbered levels, and from right to left for even-numbered levels.

Examples:

Input: root = [1, 2, 3, 4, 5, 6, 7]
Output: [1, 3, 2, 4, 5, 6, 7]
Explanation:
Level 1 (left to right): [1]
Level 2 (right to left): [3, 2]
Level 3 (left to right): [4, 5, 6, 7]
Final result: [1, 3, 2, 4, 5, 6, 7]

Input: root = [7, 9, 7, 8, 8, 6, N, 10, 9]
Output: [7, 7, 9, 8, 8, 6, 9, 10]
Explanation:
Level 1 (left to right): [7]
Level 2 (right to left): [7, 9]
Level 3 (left to right): [8, 8, 6]
Level 4 (right to left): [9, 10]
Final result: [7, 7, 9, 8, 8, 6, 9, 10]

Constraints:
1 ≤ size of binary tree, Node.data ≤ 105

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(n)

Company Tags
Flipkart    Amazon  Microsoft   Snapdeal    FactSet     Hike    Walmart     Cisco

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;

        }
    }

    public static ArrayList<Integer> zigzagTraversal(Node root){

        // Answer arrayList
        ArrayList<Integer> ans = new ArrayList<>();

        // Queue for level wise traversal
        Queue<Node> q = new LinkedList<>();

        if( root == null ) return ans;

        // Adding root node in a q
        q.add(root);
        // Flag for zigzag traversal/pattern
        boolean leftToRight = true;

        while( !q.isEmpty() ){

            int size = q.size();
            ArrayList<Integer> currLevel = new ArrayList<>();

            // traversing all nodes from current level
            for( int i = 0; i < size; i++ ){

                Node front = q.remove();
                currLevel.add(front.data);

                if( front.left != null ){
                    q.add(front.left);
                }

                if( front.right != null ){
                    q.add(front.right);
                }

            }

            // right to left for even-numbered level
            if( !leftToRight ){
                Collections.reverse(currLevel);
            }

            ans.addAll(currLevel);

            // for alternate level (for zigzag pattern)
            leftToRight = !leftToRight;
        }
        return ans;
    }

    //  BINARY TREE ZIGZAG LEVEL ORDER TRAVERSAL (leet code)

    /*

    Given the root of a binary tree, return the zigzag level order traversal of its nodes' values. (i.e., from left to right, then right to left for the next level and alternate between).

Example 1:
Input: root = [3,9,20,null,null,15,7]
Output: [[3],[20,9],[15,7]]

Example 2:
Input: root = [1]
Output: [[1]]

Example 3:
Input: root = []
Output: []

Constraints:

The number of nodes in the tree is in the range [0, 2000].
-100 <= Node.val <= 100

     */

    public  static class TreeNode{

        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val){

            this.val = val;

        }
    }

    public List<List<Integer>> zigzagLevelOrder(TreeNode root){

        List<List<Integer>> ans = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();

        if( root == null ) return ans;

        q.add(root);
        boolean leftToRight = true;

        while( !q.isEmpty() ){

            int size = q.size();
            List<Integer> currLevel = new ArrayList<>();

            for( int i = 1; i <= size; i++ ){

                TreeNode front = q.remove();
                currLevel.add(front.val);

                if( front.left != null ){
                    q.add(front.left);
                }

                if( front.right != null ){
                    q.add(front.right);
                }

            }

            if( !leftToRight ){
                Collections.reverse(currLevel);
            }

            ans.add(currLevel);

            leftToRight = !leftToRight;
        }
        return ans;
    }

    static void main() {

        zigzagTreeTraversal tree = new zigzagTreeTraversal();

        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        Node g = new Node(7);

        //          1
        //         / \
        //        2   3
        //       / \ / \
        //      4  5 6  7

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.left = f; c.right = g;

        TreeNode a1 = new TreeNode(1);
        TreeNode b1 = new TreeNode(2);
        TreeNode c1 = new TreeNode(3);
        TreeNode d1 = new TreeNode(4);
        TreeNode e1 = new TreeNode(5);
        TreeNode f1 = new TreeNode(6);
        TreeNode g1 = new TreeNode(7);

        a1.left = b1; a1.right = c1;
        b1.left = d1; b1.right = e1;
        c1.left = f1; c1.right = g1;

        System.out.println(
                "Zigzag Traversal: " + zigzagTraversal(a)
        );

        System.out.println(
                "Zigzag Traversal: " + tree.zigzagLevelOrder(a1)
        );
    }
}
