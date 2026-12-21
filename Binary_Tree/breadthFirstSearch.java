package DSA_LoveBabbar.Binary_Tree;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class breadthFirstSearch {

    // Level Order Traversal (BFS)
    // BFS (Breadth First Search)

    public static class Node{

        int val;
        Node left;
        Node right;

        Node(int val){

            this.val = val;
        }
    }

    public static class Pair{

        Node node;
        int level;

        Pair(Node node, int level){

            this.node = node;
            this.level = level;
        }
    }

    static void main() {

        Node a = new Node(3);
        Node b = new Node(4);
        Node c = new Node(2);
        Node d = new Node(-1);
        Node e = new Node(1);
        Node f = new Node(7);
        Node g = new Node(9);
        Node h = new Node(6);

        //      3
        //     / \
        //    4   2
        //   / \ / \
        // -1  1 7  9
        //    /
        //   6

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.left = f; c.right = g;
        e.left = h;

        System.out.print("Level Order Traversal: ");
        levelOrder(a);

        System.out.println("Level Order Line Wise Traversal: ");
        levelOrderLineWise(a);

    }

    private static void levelOrderLineWise(Node root) {

        Deque<Pair> q2 = new ArrayDeque<>();
        int currLevel = 0;
        q2.add(new Pair(root,0));

        while( !q2.isEmpty() ){

            Pair front = q2.remove();

            if( front.level != currLevel ){
                currLevel++;
                System.out.println();
            }
            System.out.print(front.node.val+" ");

            if( front.node.left != null ){

                q2.add(new Pair(front.node.left, front.level+1));
            }

            if( front.node.right != null ){

                q2.add(new Pair(front.node.right, front.level+1));
            }

        }

    }

    private static void levelOrder(Node root) {

        Deque<Node> q = new ArrayDeque<>();
        q.add(root);

        while(!q.isEmpty()){
            // Step 1 -> Front element ko remove kar ke print kardo(in queue)
            Node front = q.remove();
            System.out.print(front.val+" ");
            // Step 2- > Uske baad, front ke left and right child ko add kardo(in queue)
            if( front.left != null ) q.add(front.left);
            if( front.right != null ) q.add(front.right);

        }
        System.out.println();
    }
}
