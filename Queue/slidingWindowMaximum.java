package DSA_LoveBabbar.Queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class slidingWindowMaximum {

    //  SLIDING WINDOW MAXIMUM

    /*

    You are given an array of integers nums, there is a sliding window of size k which is moving from the very left of the array to the very right. You can only see the k numbers in the window. Each time the sliding window moves right by one position.

Return the max sliding window.

Example 1:

Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
Output: [3,3,5,5,6,7]
Explanation:
Window position                Max
---------------               -----
[1  3  -1] -3  5  3  6  7       3
 1 [3  -1  -3] 5  3  6  7       3
 1  3 [-1  -3  5] 3  6  7       5
 1  3  -1 [-3  5  3] 6  7       5
 1  3  -1  -3 [5  3  6] 7       6
 1  3  -1  -3  5 [3  6  7]      7

Example 2:

Input: nums = [1], k = 1
Output: [1]


Constraints:

1 <= nums.length <= 105
-104 <= nums[i] <= 104
1 <= k <= nums.length

     */

    public int[] maxSlidingWindow(int[] arr, int k){

        Deque<Integer> dq = new ArrayDeque<>();
        // dq used for storing the index of elements from arr
        int n = arr.length;
        int[] ans = new int[n-k+1];
        int ansIndex = 0;

        // Step 1 -> Creating first processing window of size k
        for( int i = 0; i < k; i++ ){

            int element = arr[i];
            // While moving from right to left in dq
            // Check whether the index i element from dq is smaller from current adding index element
            // then pop the smaller element index
            // because we want bigger element at front of dq to return max number for particular window
            while( !dq.isEmpty() && arr[dq.peekLast()] < element ){
                dq.pollLast();
            }
            // else
            dq.offer(i);
        }

        // Step 2 -> building answer array
        ans[ansIndex] = arr[dq.peekFirst()];
        ansIndex++;

        // Step 3 -> Create remaining processing windows by maintaining size k - remove,add, store ans
        for( int i = k; i < n; i++ ){

            // removing irrelevant element index i.e. not fitting in windows range of index
            while( !dq.isEmpty() && dq.peekFirst() <= i-k){
                dq.pollFirst();
            }

            // adding further element index
            int element = arr[i];
            while( !dq.isEmpty() && arr[dq.peekLast()] < element ){
                dq.pollLast();
            }
            dq.offerLast(i);

            // storing ans
            ans[ansIndex] = arr[dq.peekFirst()];
            ansIndex++;
        }
        return ans;
    }

    static void main() {

        slidingWindowMaximum ans = new slidingWindowMaximum();

        int[] arr ={1,3,-1,-3,5,3,6,7};
        int k = 3;
        int[] output = ans.maxSlidingWindow(arr,k);
        System.out.print("Max sliding window: ");
        for( int i : output ){
            System.out.print(i+" ");
        }
    }
}
