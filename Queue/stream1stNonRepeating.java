package DSA_LoveBabbar.Queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class stream1stNonRepeating {

    //  STREAM FIRST NON-REPEATING

    /*

    Given a string s consisting of only lowercase alphabets, for each index i in the string (0 ≤ i < n),
    find the first non-repeating character in the prefix s[0..i]. If no such character exists, use '#'.

Examples:

Input: s = "aabc"
Output: a#bb
Explanation:
At i=0 ("a"): First non-repeating character is 'a'.
At i=1 ("aa"): No non-repeating character, so '#'.
At i=2 ("aab"): First non-repeating character is 'b'.
At i=3 ("aabc"): Non-repeating characters are 'b' and 'c'; 'b' appeared first, so 'b'.

Input: s = "bb"
Output: "b#"
Explanation:
At i=0 ("b"): First non-repeating character is 'b'.
At i=1 ("bb"): No non-repeating character, so '#'.

Constraints:
1 ≤ s.size() ≤ 105

Expected Complexities
Time Complexity: O(n)
Auxiliary Space: O(1)

Company Tags
Flipkart    Amazon  Microsoft   FactSet Payu Adobe   Yahoo

     */

    public String firstNonRepeating(String s){

        //Create string builder to build answer in string
        StringBuilder ans = new StringBuilder();
        // Create freq array to track the frequencies of chars in a string
        int[] freq = new int[26];
        // create q to achieve FIFO ordering
        Deque<Character> q = new ArrayDeque<>();

        for( int i = 0; i < s.length(); i++ ){

            char ch = s.charAt(i);
            // Step 1 -> Update freq in array or map
            freq[ch-'a']++;
            // Step 2 -> insert in queue
            q.offer(ch);
            // Step 3 -> remove from q, freq > 1, left to right
            while( !q.isEmpty() && freq[q.peek()-'a'] > 1 ){
                q.poll();
            }

            if( !q.isEmpty() ){
                ans.append(q.peek());
            }
            else{
                ans.append('#');
            }
        }
        return ans.toString();
    }

    static void main() {

        stream1stNonRepeating ans = new stream1stNonRepeating();

        String s = "aabc";
        String output = ans.firstNonRepeating(s);

        System.out.println(
                "Stream first non-repeating: " + output
        );
    }
}
