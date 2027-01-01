package DSA_LoveBabbar.Binary_Search_Tree;

public class arrayToBST {

    //  ARRAY TO BST

    /*

    Given a sorted array arr[]. Convert it into a Height Balanced Binary Search Tree (BST) and return the root of the BST.

Height-balanced BST means a binary tree in which the depth of the left subtree and the right subtree of every node never differ by more than 1.

Note: You can return any BST, the driver code will check the BST, and print true if it is a Height-balanced BST else print false.

Examples :

Input: arr[] = [10, 20, 30]
Output: true
Explanation: Only possible Height Balanced BST will be [20, 10, 30]
//          20
//         /  \
//        10  30

Input: arr[] = [1, 5, 9, 14, 23, 27]
Output: true
Explanation: One of the possible Height Balanced BST will be [9, 1, 23, N, 5, 14, 27]
//          9
//         / \
//        1  23
//         \ / \
//         5 14 27

Constraints:
1 ≤ arr.size(), arr[i] ≤ 105

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(n)

Company Tags
Snapdeal    Adobe   Cisco

     */

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){

            this.data = data;

        }
    }

    public static Node convert(int[] arr, int low, int high){

        // Base case
        if( low > high ){
            return null;
        }
        // Ek case mein solve karunga
        int mid = (low + high)/2;
        Node root = new Node(arr[mid]);
        // Baaki recursion sambhal lega
        root.left = convert(arr,low,mid-1);
        root.right = convert(arr,mid+1,high);
        return root;

    }

    public static Node sortedArrayToBST(int[] arr){

        int n = arr.length;
        return convert(arr,0,n-1);

    }

    public static void display(Node root){

        if( root == null ){
            return;
        }

        System.out.print(root.data+" ");
        display(root.left);
        display(root.right);

    }

    static void main() {

        int[] arr = {1, 5, 9, 14, 23, 27};
        Node ans = sortedArrayToBST(arr);
        System.out.print(
                "Sorted array to BST(preorder): "
        );
        display(ans);
        System.out.println();
    }
}
