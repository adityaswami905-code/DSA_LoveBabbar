package DSA_LoveBabbar.Queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class recentCounter {

    //  NUMBER OF RECENT CALLS

    /*

    You have a RecentCounter class which counts the number of recent requests within a certain time frame.

Implement the RecentCounter class:

RecentCounter() Initializes the counter with zero recent requests.
int ping(int t) Adds a new request at time t, where t represents some time in milliseconds, and returns the number of requests that have happened in the inclusive range [t - 3000, t], that is, the new request plus every earlier request that is no more than 3000 milliseconds older.
It is guaranteed that every call to ping uses a strictly larger value of t than the previous call.

Example 1:

Input
["RecentCounter", "ping", "ping", "ping", "ping"]
[[], [1], [100], [3001], [3002]]
Output
[null, 1, 2, 3, 3]

Explanation
RecentCounter recentCounter = new RecentCounter();
recentCounter.ping(1);     // requests = [1], range is [-2999,1], return 1
recentCounter.ping(100);   // requests = [1, 100], range is [-2900,100], return 2
recentCounter.ping(3001);  // requests = [1, 100, 3001], range is [1,3001], return 3
recentCounter.ping(3002);  // requests = [1, 100, 3001, 3002], range is [2,3002], return 3


Constraints:
1 <= t <= 109
Each test case will call ping with strictly increasing values of t.
At most 104 calls will be made to ping.

     */

    public static class RecentCounter{

        Deque<Integer> q = new ArrayDeque<>();
    }

    public int ping(int t,Deque<Integer> q){

        // add the given ping into q
        q.offer(t);

        // check whether the given ping t lies in the range [t-3000,t] inclusive
        while( !q.isEmpty() && q.peek() < t-3000 ){
            q.poll();
        }

        // After removing invalid ping t from the range return the total number of valid ping t which lies in range[t-3000,t] inclusive
        return q.size();
    }

    static void main() {

        Deque<Integer> q = new ArrayDeque<>();

        recentCounter queue = new recentCounter();
        System.out.println(queue.ping(1,q));

        System.out.println(queue.ping(100,q));
        System.out.println(queue.ping(3001,q));
        System.out.println(queue.ping(3002,q));
    }
}
