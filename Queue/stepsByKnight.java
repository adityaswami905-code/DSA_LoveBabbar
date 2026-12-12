package DSA_LoveBabbar.Queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class stepsByKnight {

    // MINIMUM STEPS BY KNIGHT

    /*

    Given a square chessboard of size n × n, the initial position knightPos and target position targetPos of a Knight are given. Find the minimum number of moves required for the Knight to reach targetPos.

A Knight moves in an L-shape, covering 2 cells in one direction and 1 cell perpendicular to it. From (x, y), it can move to: (x ± 2, y ± 1) and (x ± 1, y ± 2)

This gives at most 8 possible moves:

Note: The positions are given using 1-based indexing.

Examples:

Input: n = 3, knightPos[] = [3, 3], targetPos[]= [1, 2]
Output: 1
Explanation: Knight takes 1 step to reach from (3, 3) to (1 ,2).

Input: n = 6, knightPos[] = [1, 3], targetPos[] = [5, 1]
Output: 2
Explanation: In above diagram Knight takes 2 step to reach from (1, 3) to (5, 0): (1, 3) -> (3, 2) -> (5, 1)

Constraints:

n ≤ 1000
2 ≤ knightPos.size(), targetPos.size() ≤ 2
1 ≤ knightPos[i], targetPos[i] ≤ n

Expected Complexities
Time Complexity: O(n^2)
Auxiliary Space: O(n^2)

Company Tags
Flipkart    Amazon  Microsoft   OYORooms    MakeMyTrip  GoldmanSachs    Intuit Linkedin

     */

    public int minStepsToReachTarget(int[] knightPos, int[] targetPos, int n){

        // Possible 8 movements by knight are
        int[] dx = {-2, -1, +1, +2, +2, +1, -1, -2};
        int[] dy = {+1, +2, +2, +1, -1, -2, -2, -1};

        // 0-based indexing is given, converting into 1-based indexing
        int startX = knightPos[0]-1;
        int startY = knightPos[1]-1;

        int targetX = targetPos[0]-1;
        int targetY = targetPos[1]-1;

        // Initializing required data structures
        Deque<int[]> q = new ArrayDeque<>();
        // which contains: 1 -> initial x coordinate
        // 2 -> initial y coordinate
        // 3 -> and initial steps i.e. zero
        q.offer(new int[]{startX, startY, 0});
        // initializing visited D.S. to maintain track
        boolean[][] visited = new boolean[n][n];
        visited[startY][startY] = true;

        // Main logic
        while( !q.isEmpty() ){

            int[] curr = q.poll();

            int oldX = curr[0];
            int oldY = curr[1];
            int oldSteps = curr[2];

            // Check whether the old coordinates or front coordinates are equal or not
            // if yes then return the ans
            if( targetX == oldX && targetY == oldY ){
                return oldSteps;
            }

            // if not equal to the destination coordinates, then try all other 8 movements
            for( int i = 0; i < 8; i++ ){

                int newX = oldX + dx[i];
                int newY = oldY + dy[i];

                // check whether the new coordinates are safe
                if( newX >= 0 && newY >= 0 && newX < n && newY < n && !visited[newX][newY] ){
                    q.offer(new int[]{newX, newY, oldSteps+1});
                    visited[newX][newY] = true;
                }
            }
        }
        return -1;
    }

    static void main() {

        stepsByKnight ans = new stepsByKnight();

        int[] knightPos = {1, 3};
        int[] targetPos = {5, 1};
        int n = 6;

        int output = ans.minStepsToReachTarget(knightPos,targetPos,n);
        System.out.println(
                "Minimum steps to reach target: " + output
        );
    }
}
