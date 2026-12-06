package DSA_LoveBabbar.Queue;

import java.util.LinkedList;
import java.util.Queue;

public class implementStackUsingQueue {

    //  IMPLEMENT STACK USING QUEUES

    /*

    Implement a last-in-first-out (LIFO) stack using only two queues. The implemented stack should support all the functions of a normal stack (push, top, pop, and empty).

Implement the MyStack class:

void push(int x) Pushes element x to the top of the stack.
int pop() Removes the element on the top of the stack and returns it.
int top() Returns the element on the top of the stack.
boolean empty() Returns true if the stack is empty, false otherwise.
Notes:

You must use only standard operations of a queue, which means that only push to back, peek/pop from front, size and is empty operations are valid.
Depending on your language, the queue may not be supported natively. You may simulate a queue using a list or deque (double-ended queue) as long as you use only a queue's standard operations.

Example 1:
Input
["MyStack", "push", "push", "top", "pop", "empty"]
[[], [1], [2], [], [], []]
Output
[null, null, null, 2, 2, false]
Explanation
MyStack myStack = new MyStack();
myStack.push(1);
myStack.push(2);
myStack.top(); // return 2
myStack.pop(); // return 2
myStack.empty(); // return False

Constraints:
1 <= x <= 9
At most 100 calls will be made to push, pop, top, and empty.
All the calls to pop and top are valid.

     */

    Queue<Integer> q1;
    Queue<Integer> q2;

    public implementStackUsingQueue(){
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }

    public void push(int x){

//        Step 1 -> insert into q2
        q2.offer(x);

        // Step 2 -> add all elements from q1 into q2
        while( !q1.isEmpty() ){
            q2.offer(q1.poll());
        }

        // Step 3 -> swap
        Queue<Integer> temp = q1;
                        q1 = q2;
                        q2 = temp;

        /*

        Though we can solve this problem using single queue also
        i.e.

        q1.offer(x);

        int n = q1.size()-1;

        for( int i = 1; i <= n; i++ ){

            int value = q1.poll();
            q1.offer(value);
        }

         */
    }

    public int pop(){
        return q1.poll();
    }

    public int top(){
        return q1.peek();
    }

    public boolean empty(){
        return q1.isEmpty();
    }

    static void main() {

        implementStackUsingQueue st = new implementStackUsingQueue();
        st.push(10);
        st.push(20);
        st.push(30);

        System.out.println("Top: " + st.top());

        System.out.println("Pop: " + st.pop());

        System.out.println("Top: " + st.top());

        System.out.println("Empty: " + st.empty());

    }
}
