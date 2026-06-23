//Implementation of Queue using Array (inefficient)
// import java.util.*;
// public class QueueB {
//     static class Queue{
//         static int arr[];
//         static int size;
//         static int rear;
//         Queue(int n){
//             arr = new int[n];
//             size = n;
//             rear = -1;
//         }
//         public static boolean isEmpty(){
//             return rear == -1;
//         }
//         //add                     //O(1)
//         public static void add(int data){
//             if(rear == size - 1){
//                 System.out.println("Queue is full");
//                 return;
//             }
//             rear = rear + 1;
//             arr[rear] = data;
//         }
//         //remove                   //O(n)
//         public static int remove(){
//             if(isEmpty()){
//                 System.out.println("Queue is empty");
//                 return -1;
//             }
//             int front = arr[0];
//             //shift
//             for(int i=0; i<rear; i++){
//                 arr[i] = arr[i+1];
//             }
//             rear = rear - 1;
//             return front;
//         }
//         //peek                   //O(1)
//         public static int peek(){
//             if(isEmpty()){
//                 System.out.println("Queue is empty");
//                 return -1;
//             }
//             return arr[0];
//         }
//     }
//     public static void main(String[] args) {
//         Queue q = new Queue(5);
//         q.add(1);
//         q.add(2);
//         q.add(3);
//         while(!q.isEmpty()){
//             System.out.println(q.peek());
//             q.remove();
//         }   
//     }
// }

//circular queue using array 

// import java.util.*; 
// public class QueueB {
//     static class Queue {
//         static int arr[];
//         static int size;
//         static int front;
//         static int rear;

//         Queue(int n) {
//             arr = new int[n];
//             size = n;
//             front = 0;
//             rear = 0;
//         }

//         public static boolean isEmpty() {
//             return front == rear;
//         }

//         // add                     // O(1)
//         public static void add(int data) {
//             if ((rear + 1) % size == front) {
//                 System.out.println("Queue is full");
//                 return;
//             }
//             arr[rear] = data;
//             rear = (rear + 1) % size;
//         }

//         // remove                  // O(1)
//         public static int remove() {
//             if (isEmpty()) {
//                 System.out.println("Queue is empty");
//                 return -1;
//             }
//             int data = arr[front];
//             front = (front + 1) % size;
//             return data;
//         }

//         // peek                   // O(1)
//         public static int peek() {
//             if (isEmpty()) {
//                 System.out.println("Queue is empty");
//                 return -1;
//             }
//             return arr[front];
//         }
//     }

//     public static void main(String[] args) {
//         Queue q = new Queue(5);
//         q.add(1);
//         q.add(2);
//         q.add(3);
//         q.remove(); // remove 1
//         q.remove(); // remove 2
//         q.add(4);   
//         q.add(5);
//         while (!q.isEmpty()) {
//             System.out.println(q.peek());
//             q.remove();
//         }
//     }
// }

// queue implementation using linked list   O(1) for add remove peek

// import java.util.*;
// public class QueueB{
//     static class Node{
//         int data;
//         Node next;
//         Node(int data){
//             this.data = data;
//             this.next = null;
//         }
//     }
//     static class Queue{
//         static Node head = null;
//         static Node tail = null;
//         public static boolean isEmpty(){
//             return head == null && tail == null ;
//         }
//         //add
//         public static void add(int data){
//             Node newNode = new Node(data);
//             if(head == null){
//                 head=tail=newNode;
//                 return;
//             }
//             tail.next = newNode;
//             tail= newNode;
//         }
//         //remove
//         public static int remove(){
//             if(isEmpty()){
//                 System.out.println("empty queue");
//                 return-1;
//             }
//             int front = head.data;
//             if(tail==head){
//                 tail=head=null;
//             } else{
//                 head = head.next;
//             }
//             return front;
//         }
//         //peek
//         public static int peek(){
//             if(isEmpty()){
//                 System.out.println("empty queue");
//                 return-1;
//             }
//             return head.data;
//         }
//     }
//     public static void main (String args[]){
//         Queue q = new Queue ();
//         q.add(1);
//         q.add(2);
//         q.add(3);
//         while(!q.isEmpty()){
//             System.out.println(q.peek());
//             q.remove();
//         }
//     }
// }

// queue implementation using java inbuilt linkedlist class   O(1) for add remove peek


// import java.util.*;
// public class QueueB{
//     public static void main(String args[]){
//         Queue<Integer> q = new LinkedList<>();   //ArrayDeque
//         q.add(1);
//         q.add(2);
//         q.add(3);
//         while(!q.isEmpty()){
//             System.out.println(q.peek());
//             q.remove();
//         }
//     }
// }

// reverse a queue      // using stack    O(n)

//  import java.util.*;
//  public class QueueB{
//      public static void reverse (Queue<Integer> q){
//          Stack<Integer> s = new Stack<>();
//          while(!q.isEmpty()){
//              s.push(q.remove());
//          }
//          while(!s.isEmpty()){
//              q.add(s.pop());
//          }
//      }
//      public static void main(String args[]){
//          Queue<Integer> q = new LinkedList<>();
//          q.add(1);
//          q.add(2);
//          q.add(3);
//          reverse(q);
//          while(!q.isEmpty()){
//              System.out.println(q.remove()+" ");
//          }
//          System.out.println();
//      }
//  }

// deque double ended queue      O(1) for add remove peek at both ends

// import java.util.*;
// public class QueueB{
//     public static void main(String args[]){
//         Deque<Integer> deque = new LinkedList<>();
//         deque.addFirst(1);
//         deque.addFirst(2);
//         deque.addLast(3);
//         deque.addLast(4);
//         System.out.println(deque);
//         deque.removeFirst();
//         deque.removeLast();
//         System.out.println(deque);
//         System.out.println(deque.getFirst());
//         System.out.println(deque.getLast());
//     }
// }  














