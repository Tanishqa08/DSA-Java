// import java.util.*;

// public class linkedlist {
//     public static class Node {
//         int data;
//         Node next;

//         public Node(int data) {
//             this.data = data;
//             this.next = null;
//         }
//     }

//     public static Node head;
//     public static Node tail;
//     public int size;

//     public void addFirst(int data) {
//         // step1 create new node
//         Node newNode = new Node(data);
//         size++;
//         if (head == null) {
//             head = tail = newNode;
//             return;
//         }
//         // step2
//         newNode.next = head; // linking
//         // step3
//         head = newNode;
//     }

//     public void addLast(int data) {
//         Node newNode = new Node(data);
//         size++;
//         if (head == null) {
//             head = tail = newNode;
//             return;
//         }
//         tail.next = newNode;
//         tail = newNode;
//     }

//     public void add(int idx, int data) {
//         if (idx == 0) {
//             addFirst(data);
//             return;
//         }
//         Node newNode = new Node(data);
//         size++;
//         Node temp = head;
//         int i = 0;
//         while (i < idx - 1) {
//             temp = temp.next;
//             i++;
//         }
//         newNode.next = temp.next;
//         temp.next = newNode;
//     }

//     public void print() {
//         Node temp = head;
//         while (temp != null) {
//             System.out.print(temp.data + "-->");
//             temp = temp.next;
//         }
//         System.out.println("null");
//     }

//     public int removeFirst() {
//         if (size == 0) {
//             System.out.println("Linked List is empty");
//             return Integer.MIN_VALUE;
//         } 
//         else if (size == 1) {
//             int val = head.data;
//             head = tail = null;
//             size = 0;
//             return val;
//         }
//         int val = head.data;
//         head = head.next;
//         size--;
//         return val;
//     }

//     public int removeLast(){
//         if(size==0){
//             System.out.println("ll is empty");
//             return Integer.MIN_VALUE;
//         }
//         else if(size==1){
//             int value = head.data;
//             head=tail=null;
//             size=0;
//             return value;
//         }
//         // find node just before tail
//         Node prev = head;
//         for (int i = 0; i <size - 2; i++) {  //prev= size-2
//             prev = prev.next;
//         }
//         int value = tail.data;    // tail.data
//         prev.next = null;
//         tail = prev;
//         size--;
//         return value;
//     }

//     public int itrSearch(int key){      //linear search time complexity O(n)
//         Node temp = head;
//         int i = 0;
//         while(temp != null){
//             if(temp.data==key){
//                 return i;
//             }
//             else{
//                 temp = temp.next;
//                 i++;
//             }
//         }
//         return -1;
//     }

//     public int recSearch(int key){     // linear search using recursion O(n)
//         return helper(head, key);
//     }
//     public int helper(Node head, int key){
//         if(head ==null){
//             return -1;
//         }
//         if(head.data == key){
//             return 0;
//         }
//         int idx = helper(head.next, key);
//         if(idx == -1){
//             return -1;
//         }
//         else{
//             return idx+1;
//         }
//     }   

//     public void reverse(){   //O(n)
//         Node prev = null;
//         Node curr = tail= head ;
//         Node next;

//         while(curr!=null){
//             next = curr.next;
//             curr.next = prev;
//             prev = curr;
//             curr = next; 
//         }
//         head = prev;
//     }

//     public void deleteNthFromEnd(int n){   // O(n)
//         //calculate size 
//         int size = 0;
//         Node temp = head;
//         while(temp!=null){
//             temp = temp.next;
//             size++;
//         }
//         if(n==size){
//             head = head.next;  //remove first
//             return;
//         }
//         int i = 1;
//         int iToFind = size-n;
//         Node prev = head;
//         while(i<iToFind){
//             prev = prev.next;
//             i++;
//         }
//         prev.next = prev.next.next;
//         return;
//     }


    
//     public static void main(String args[]) {
//         linkedlist ll = new linkedlist();
//         ll.addFirst(2);
//         ll.addFirst(1);
//         ll.addLast(4);
//         ll.addLast(5);
//         ll.add(2,3);
//         ll.print();
//         ll.removeFirst();
//         ll.print();
//         ll.removeLast();
//         ll.print();
//         System.out.println(ll.size);
//         System.out.println(ll.itrSearch(4));
//         System.out.println(ll.itrSearch(5));
//         System.out.println(ll.recSearch(3));
//         ll.reverse();
//         ll.print();
//         ll.deleteNthFromEnd(2);
//         ll.print();
//     }
// }

// CHECK PALINDROME USING LINKEDLIST    // O(n)

// import java.util.*;

// public class linkedlist {
//     public static class Node {
//         int data;
//         Node next;

//         public Node(int data) {
//             this.data = data;
//             this.next = null;
//         }
//     }
//     public static Node head;
//     public static Node tail;
//     public int size;

//     public void addLast(int data) {
//         Node newNode = new Node(data);
//         size++;
//         if (head == null) {
//             head = tail = newNode;
//             return;
//         }
//         tail.next = newNode;
//         tail = newNode;
//     }

//     public void print() {
//         Node temp = head;
//         while (temp != null) {
//             System.out.print(temp.data + "-->");
//             temp = temp.next;
//         }
//         System.out.println("null");
//     }

// // Slow-Fast Approach
//     public Node findMid(Node head){
//         Node slow = head;
//         Node fast = head;
//         while(fast!=null && fast.next!=null){
//             slow = slow.next;   //+1
//             fast = fast.next.next;   //+2
//         }
//         return slow;   // slow is my midNode
//     }

//     public boolean checkPalindrome(){
//         if(head==null || head.next==null){
//             return true;
//         }

//         //step 1- find mid
//         Node mid = findMid(head);

//         //step 2- reverse 2nd half
//         Node prev = null;
//         Node curr = mid;
//         Node next;
//         while(curr!=null){
//             next = curr.next;
//             curr.next = prev;
//             prev = curr;
//             curr = next;
//         }

//         //step 3- check left half and right half
//         Node left = head;
//         Node right = prev; // right half head
//         while(right!=null){
//             if(left.data != right.data){
//                 return false;
//             }
//             left = left.next;
//             right = right.next;
//     }
//     return true;
//     }

// public static void main(String args[]) {
//     linkedlist ll = new linkedlist();
//     ll.addLast(1);
//     ll.addLast(2);
//     ll.addLast(2);
//     ll.addLast(1);
//     ll.print();
//     System.out.println(ll.checkPalindrome());
// }
// }


// CYCLE DETECTION IN LINKEDLIST  // O(n)

// import java.util.*;

// public class linkedlist {
//     public static class Node {
//         int data;
//         Node next;  
//         public Node(int data) {
//             this.data = data;
//             this.next = null;
//         }
//     }
//     public static Node head;    
//     public static Node tail;

//     public static boolean isCycle(){  //Floyd's Cycle Detection Algorithm
//         Node slow = head;
//         Node fast = head;
//         while(fast!=null && fast.next!= null ){
//             slow = slow.next;
//             fast = fast.next.next;
//             if(slow==fast){
//                 return true;  //cycle exists
//             }
//         }
//         return false;  //cycle doesn't exists
//     }

// //REMOVE CYCLE IN LINKEDLIST

//     public static void removeCycle(){
//         //detect cycle 
//         Node slow = head;
//         Node fast = head;
//         boolean cycle = false;
//         while (fast != null & fast.next != null ){
//             slow = slow.next;
//             fast = fast.next.next;
//             if(fast == slow){
//                 cycle = true;
//                 break;
//             }
//         }
//         if(cycle = false){
//             return;
//         }

//         //find meeting point 
//         slow = head;
//         Node prev = null;  //last node 
//         while (slow!=fast){
//             prev=fast;  
//             slow = slow.next;
//             fast = fast.next;
//         }

//         //remove cycle 
//         prev.next = null; 
//     }

//     public static void main(String args[]){
//       head = new Node(1); 
//       Node temp = new Node(2);
//       head.next = temp;
//       head.next.next = new Node(3);
//       head.next.next.next = temp;   // cycle created here
//       //1->2->3->2
//       System.out.println(isCycle());
//       removeCycle();
//       System.out.println(isCycle());
//     }
// }

// USING JAVA'S BUILT IN LINKEDLIST CLASS

import java.util.LinkedList;
public class linkedlist {
    public static void main(String args[]){
        LinkedList<Integer> ll = new LinkedList<>();
        ll.addFirst(1);
        ll.addLast(2);
        ll.add(1,3);  //index , element
        System.out.println(ll);
        ll.removeFirst();
        System.out.println(ll);
        ll.removeLast();
        System.out.println(ll);
        System.out.println(ll.contains(3));
        System.out.println(ll.size());
    }
}













































