package DSA_LoveBabbar.Queue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class reverseFirstKOfQueue {

    //  REVERSE FIRST K OF QUEUE

    /*

    Given an integer k and a queue of integers, we need to reverse the order of the first k elements of the queue, leaving the other elements in the same relative order.

Only following standard operations are allowed on queue.

enqueue(x) : Add an item x to rear of queue
dequeue() : Remove an item from front of queue
size() : Returns number of elements in queue.
front() : Finds front item.

Note:

The above operations represent the general processings.
In-built functions of the respective languages can be used to solve the problem.
If the size of queue is smaller than the given k , then return the original queue.

Examples:

Input: q = [1, 2, 3, 4, 5], k = 3
Output: [3, 2, 1, 4, 5]
Explanation: After reversing the first 3 elements from the given queue the resultant queue will be [3, 2, 1, 4, 5]

Input: q = [4, 3, 2, 1], k = 4
Output: [1, 2, 3, 4]
Explanation: After reversing the first 4 elements from the given queue the resultant queue will be [1, 2, 3, 4]

Constraints:
1 ≤ q.size(), q[i], k ≤ 105

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(n)

Company Tags
Amazon

     */

    public Queue<Integer> reverseFirstK(Queue<Integer> q, int k){

        int n = q.size();

        // Edge case
        if( k > n ){
            return q;
        }

        // Step 1 -> Initially k elements ko q se poll karke st mein push karenge
        // aur phir se wapas se q mein offer karenge st se pop karke
        // isse k elements ka order reverse hoga
        Deque<Integer> st = new ArrayDeque<>();
        for( int i = 1; i <= k; i++ ){
            st.push(q.poll());
        }

        while( !st.isEmpty() ){
            q.offer(st.pop());
        }

        // Step 2 -> iss se order toh reverse hoga lekin ye k elements end mein add hoge q ke
        // so to keep them in front , poll the elements from q and offer again into same q
        // due to which we get reverse order of k elements in q at front
        for( int i = 1; i <= n-k; i++ ){
            q.offer(q.poll());
        }

        return q;
    }

    static void main() {

        Queue<Integer> q = new LinkedList<>();

        q.offer(1);
        q.offer(2);
        q.offer(3);
        q.offer(4);
        q.offer(5);
        int k = 3;

        reverseFirstKOfQueue Queue = new reverseFirstKOfQueue();

        System.out.println(
                "Elements after reversing first k of Queue: " + Queue.reverseFirstK(q,k)
        );
    }
}
