package DSA_LoveBabbar.Queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class implementQueueUsingStack {

    //  IMPLEMENT QUEUE USING STACK

    /*

    Implement a first in first out (FIFO) queue using only two stacks. The implemented queue should support all the functions of a normal queue (push, peek, pop, and empty).

Implement the MyQueue class:

void push(int x) Pushes element x to the back of the queue.
int pop() Removes the element from the front of the queue and returns it.
int peek() Returns the element at the front of the queue.
boolean empty() Returns true if the queue is empty, false otherwise.
Notes:

You must use only standard operations of a stack, which means only push to top, peek/pop from top, size, and is empty operations are valid.
Depending on your language, the stack may not be supported natively. You may simulate a stack using a list or deque (double-ended queue) as long as you use only a stack's standard operations.

Example 1:

Input
["MyQueue", "push", "push", "peek", "pop", "empty"]
[[], [1], [2], [], [], []]
Output
[null, null, null, 1, 1, false]
Explanation
MyQueue myQueue = new MyQueue();
myQueue.push(1); // queue is: [1]
myQueue.push(2); // queue is: [1, 2] (leftmost is front of the queue)
myQueue.peek(); // return 1
myQueue.pop(); // return 1, queue is [2]
myQueue.empty(); // return false


Constraints:
1 <= x <= 9
At most 100 calls will be made to push, pop, peek, and empty.
All the calls to pop and peek are valid.


     */

    Deque<Integer> st1;
    Deque<Integer> st2;

    public implementQueueUsingStack(){

        st1 = new ArrayDeque<>();
        st2 = new ArrayDeque<>();
    }

    public void push(int x){

        // Step 1 -> Shift all elements from st1 to st2
        while( !st1.isEmpty() ){
            st2.push(st1.pop());
        }

        // Step 2 -> Insert x into st1
        st1.push(x);

        // Step 3 -> Shift back all the elements from st2 to st1
        while( !st2.isEmpty() ){
            st1.push(st2.pop());
        }
    }

    public int peek(){
        return st1.peek();
    }

    public int pop(){
        return st1.pop();
    }

    public boolean empty(){
        return st1.isEmpty();
    }

    static void main() {

        implementQueueUsingStack q = new implementQueueUsingStack();

        q.push(10);
        q.push(20);
        q.push(30);

        System.out.println("Top : " + q.peek());

        System.out.println("Pop : " + q.pop());
        System.out.println("Top : " + q.peek());

        System.out.println("Empty: " + q.empty());
    }
}
