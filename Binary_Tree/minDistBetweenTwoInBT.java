package DSA_LoveBabbar.Binary_Tree;

public class minDistBetweenTwoInBT {

    //  MINIMUM DISTANCE BETWEEN TWO IN BINARY TREE

    /*

    Given a binary tree with n nodes and two node values a and b, find the minimum distance between them. The distance is defined as the minimum number of edges between the two nodes.

It is guaranteed that both nodes exist in the binary tree and all node values are unique.
If two given nodes are same, return 0.
Examples :

Input:[1,2,3]
a = 2, b = 3
Output: 2
Explanation: The path between node 2 and node 3 is: 2 -> 1 -> 3.The number of edges in this path is 2, so the minimum distance is 2.

Input:[1,2,3,4,5,6,7]
a = 4, b = 7
Output: 4
Explanation: The path between node 4 and node 7 is: 4 -> 2 -> 1 -> 3 -> 7.The number of edges in this path is 4, so the minimum distance is 4.

Constraints:
2 ≤ size of binary tree ≤ 105

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(Height of the Tree)

Company Tags
Amazon    Samsung     MakeMyTrip      Ola Cabs    Linkedin    Qualcomm

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;
        }
    }

    public static Node lca(Node root, int p, int q){

        // if root is null
        if( root == null ){
            return null;
        }

        // if value of root, either matches with anyone, then he will be LCA(Lowest Common Ancestor)
        if( root.data == p || root.data == q ){
            return root;
        }

        // Search in LST(Left Sub Tree)
        Node l = lca(root.left,p,q);
        // Search in RST(Right Sub Tree)
        Node r = lca(root.left,p,q);

        // If both the value are present in LST and RST, then simply return root of that tree
        if( l != null && r != null ){
            return root;
        }
        // Else
        return ( l == null ) ? r : l;
    }

    public static void dfs(Node root, int a, int b, int depth, int[] dist){

        if( root == null ){
            return;
        }
        // Depth of a
        if( root.data == a ){
            dist[0] = depth;
        }
        // Depth of b
        if( root.data == b ){
            dist[1] = depth;
        }

        dfs(root.left,a,b,depth+1,dist);
        dfs(root.right,a,b,depth+1,dist);
    }

    public static int findDist(Node root, int a, int b){

        // Returns Lowest Common Ancestor
        Node LCA = lca(root,a,b);
        // Array to store depth of a and b
        int[] dist = {0,0};
        // Finds the depth of a and b
        dfs(root,a,b,0,dist);
        // return the minimum distance between two in binary tree
        return dist[0] + dist[1];
    }

    static void main() {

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

        int p = 4;
        int q = 7;

        System.out.println(
                "Minimum Distance Between Two In Binary Tree: " + findDist(a,p,q)
        );
    }
}
