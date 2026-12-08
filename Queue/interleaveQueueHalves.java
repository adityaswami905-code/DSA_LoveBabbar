package DSA_LoveBabbar.Queue;

import java.util.LinkedList;
import java.util.Queue;

public class interleaveQueueHalves {

    //  INTERLEAVE THE FIRST HALF OF QUEUE WITH THE SECOND HALF

    /*

    Given a queue q of even size, rearrange the queue by interleaving its first half with the second half.

Interleaving is the process of mixing two sequences by alternating their elements while preserving their relative order.
In other words, Interleaving means place the first element from the first half and then first element from the 2nd half and again second element from the first half and then second element from the 2nd half and so on.

Examples:

Input: q = [2, 4, 3, 1]
Output: [2, 3, 4, 1]
Explanation: We place the first element of the first half 2 and after that place the first element of second half 3 and after that repeat the same process one more time so the resulting queue will be [2, 3, 4, 1]

Input: q = [3, 5]
Output: [3, 5]
Explanation: We place the first element of the first half 3 and first element of the second half 5 so the resulting queue is [3, 5]

Constraints:
1 ≤ q.size() ≤ 103
1 ≤ q[i] ≤ 105

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(n)

Topic Tags
Stack   Queue   implementation

     */

    public void rearrangeQueue(Queue<Integer> q){

        Queue<Integer> q2 = new LinkedList<>();

        int fullLength = q.size();
        int halfLength = fullLength/2;

        // Step 1 -> Divide the fullLength queue into two equal halves
        for( int i = 1; i <= halfLength; i++ ){
            q2.offer(q.poll());
        }

        // Step 2 -> Now add the q2 elements in q and q elements in a q alternatively i.e. interleave
        for( int i = 1; i <= halfLength; i++ ){
            // First half elements
            q.offer(q2.poll());

            // Second half elements
            q.offer(q.poll());

        }

        // Hence, rearranged the queue by interleaving its first half with the second half.
    }

    static void main() {

        Queue<Integer> q = new LinkedList<>();

        q.offer(2);
        q.offer(3);
        q.offer(4);
        q.offer(1);

        interleaveQueueHalves queue = new interleaveQueueHalves();

        System.out.print(
                "Queue after interleave: "
        );
        queue.rearrangeQueue(q);
        System.out.print(q);
    }
}
