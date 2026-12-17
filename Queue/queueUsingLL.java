package DSA_LoveBabbar.Queue;

public class queueUsingLL {

   public static class Node{

        int val;
        Node next;

        Node(int val){

            this.val = val;
            this.next = null;
        }
    }

    static class MYQueue {

        Node head;
        Node tail;
        int size;

        int peek(){

            if( size == 0 ){
                System.out.println("Queue is Empty!");
                return -1;
            }
            return head.val;
        }

        int remove(){

            if( size == 0 ){
                System.out.println("Queue is Empty!");
                return -1;
            }

            int front = head.val;
            head = head.next;
            size--;

            return front;

        }

        void add(int val) {

            Node temp = new Node(val);

            if( size == 0 ) head = tail = temp;

            tail.next = temp;
            tail = temp;
            size++;
        }

        void display(){

            Node temp = head;

            while( temp != null ){
                System.out.print(
                        temp.val + "->"
                );
                temp = temp.next;

            }
            System.out.println("Null");
        }

    }

    static void main() {

       MYQueue queue = new MYQueue();

       queue.add(10);
       queue.add(20);
       queue.add(30);

       queue.display();

       System.out.println(queue.remove());

       queue.add(80);
       queue.display();

    }
}
