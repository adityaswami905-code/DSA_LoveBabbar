package DSA_LoveBabbar.Queue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class queueReversal {

    //  QUEUE REVERSAL

    /*

    Given a queue q containing integer elements, your task is to reverse the queue.

Examples:

Input: q[] = [5, 10, 15, 20, 25]
Output: [25, 20, 15, 10, 5]
Explanation: After reversing the given elements of the queue, the resultant queue will be 25 20 15 10 5.

Input: q[] = [1, 2, 3, 4, 5]
Output: [5, 4, 3, 2, 1]
Explanation: After reversing the given elements of the queue, the resultant queue will be 5 4 3 2 1.

Constraints:
1 ≤ q.size() ≤ 103
0 ≤ q[i] ≤ 105

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(n)

Company Tags
Amazon

     */

    public void reverseQueue(Queue<Integer> q){

        // Create a stack
        Deque<Integer> st = new ArrayDeque<>();

        // Step 1 -> shift all elements of q into st
        while( !q.isEmpty() ){
            st.push(q.poll());
        }

        // Step 2 -> then, shift back all elements from stack into q
        while( !st.isEmpty() ){
            q.offer(st.pop());
        }
        // Hence, queue reversed!
    }

    // As we used stack in the above approach to reverse a queue
    // And we know that, if stack is implemented to solve the problem
    // then, that problem can also be solved using recursion without using stack i.e. inplace queue reversal
    // Therefore

    public void reverseHelper(Queue<Integer> q2){

        // Base case
        if(q2.isEmpty()){
            return;
        }

        // 1 case mein solve karuga
        int frontElement = q2.poll();

        // Baaki recursion sambhal lega
        reverseHelper(q2);

        // recursion se wapas aate samay
        q2.offer(frontElement);
    }

    public void reverseQueue2(Queue<Integer> q2){

        reverseHelper(q2);
    }


    static void main() {

        Queue<Integer> q = new LinkedList<>();

        q.offer(10);
        q.offer(20);
        q.offer(30);
        q.offer(40);

        queueReversal queue = new queueReversal();
        System.out.println(
                "Before reverse top element is : " + q.peek()
        );
        queue.reverseQueue(q);
        System.out.println(
                "After reverse top element is : " + q.peek()
        );

        System.out.println("Using recursion");

        Queue<Integer> q2 = new LinkedList<>();

        q2.offer(10);
        q2.offer(20);
        q2.offer(30);
        q2.offer(40);

        System.out.println(
                "Before reverse top element is : " + q2.peek()
        );
        queue.reverseQueue(q2);
        System.out.println(
                "After reverse top element is : " + q2.peek()
        );
    }
}
