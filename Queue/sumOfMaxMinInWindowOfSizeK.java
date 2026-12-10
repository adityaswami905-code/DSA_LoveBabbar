package DSA_LoveBabbar.Queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class sumOfMaxMinInWindowOfSizeK {

    //  SUM OF MIN AND MAX ELEMENTS OF ALL SUBARRAYS OF SIZE K

    /*

    Given an array of integers arr, and an integer k,
    the task is to compute the sum of the minimum and maximum elements for every contiguous subarray of size k in the array.
    Your final goal is to return the total sum of these values.

For a given arr and integer k, find all contiguous subarrays of size k,
determine the minimum and maximum values for each subarray, add these values together, and accumulate the results.

Examples

• Example 1
	• Input: arr = [2, 5, -1, 7, -3, -1, -2], k = 3
	• Output: 14
	• Explanation: Sum of min and max for each window: [2 + 5] + [-1 + 5] + [-1 + 7] + [-3 + 7] + [-3 + -1] = 14.

• Example 2
	• Input: arr = [1, 3, 1, 2, 0, 5], k = 2
	• Output: 18
	• Explanation: Sum of min and max for each window: [1 + 3] + [1 + 3] + [1 + 2] + [0 + 2] + [0 + 5] = 18.


     */

    public int sumofMinAndMax(int[] arr, int k){

        int totalSum = 0;

        // DQs for storing the index of elements
        Deque<Integer> maxDQ = new ArrayDeque<>();
        Deque<Integer> minDQ = new ArrayDeque<>();

        // Step 1 -> Process first window of size k
        for( int i = 0; i < k; i++ ){

            // While moving from right to left in maxDQ, check whether the index element in arr is smaller from the current index element
            // if yes, then pop it from maxDQ
            while( !maxDQ.isEmpty() && arr[maxDQ.peekLast()] < arr[i] ){
                maxDQ.pollLast();
            }

            // While moving from right to left in minDQ, check whether the index element in arr is greater from the current index element
            // if yes, then pop it from minDQ
            while( !minDQ.isEmpty() && arr[minDQ.peekLast()] > arr[i] ){
                minDQ.pollLast();
            }

            // otherwise we are adding current index element
            maxDQ.offerLast(i);
            minDQ.offerLast(i);
        }

        totalSum = totalSum + arr[maxDQ.peekFirst()] + arr[minDQ.peekFirst()];

        // Step 2 -> processing remaining windows - remove, addition and build ans
        for( int i = k; i < arr.length; i++ ){

            // remove
            while(!maxDQ.isEmpty() && maxDQ.peekFirst() <= i-k ){
                maxDQ.pollFirst();
            }

            while( !minDQ.isEmpty() && minDQ.peekFirst() <= i-k ){
                minDQ.pollFirst();
            }

            // addition
            while( !maxDQ.isEmpty() && arr[maxDQ.peekLast()] < arr[i] ){
                maxDQ.pollLast();
            }
            maxDQ.offerLast(i);

            while( !minDQ.isEmpty() && arr[minDQ.peekLast()] > arr[i] ){
                minDQ.pollLast();
            }
            minDQ.offerLast(i);

            // build answer
            totalSum = totalSum + arr[maxDQ.peekFirst()] + arr[minDQ.peekFirst()];
        }
        return totalSum;

    }

    static void main() {

        sumOfMaxMinInWindowOfSizeK ans = new sumOfMaxMinInWindowOfSizeK();

        int[] arr = {1, 3, 1, 2, 0, 5};
        int k = 2;
        int output = ans.sumofMinAndMax(arr,k);

        System.out.println(
                "SUM OF MIN AND MAX ELEMENTS OF ALL SUBARRAYS OF SIZE " + k + " is: " + output
        );
    }
}
