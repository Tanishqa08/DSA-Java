//implementation of stack using linked list  O(1) for push pop peek

// import java.util.LinkedList;
// public class StackB {
//     static class Node{
//         int data;
//         Node next;
//         Node(int data){
//             this.data = data;
//             this.next = null; 
//         }
//     }
//     static class Stack{
//         static Node head = null;
//         public static boolean isEmpty(){
//             return head==null;
//         }
//         //push
//         public static void push(int data){
//             Node newNode = new Node(data);
//             if(isEmpty()){
//                 head = newNode;
//                 return;
//             }
//             // insert new node at head so stack grows at front
//             newNode.next = head;
//             head = newNode;
//         }
//             //pop
//             public static int pop(){
//                 if(isEmpty()){
//                     return-1;
//                 }
//                 int top = head.data;
//                 head = head.next;
//                 return top;
//             }
//             //peek
//             public static int peek(){
//                 if(isEmpty()){
//                     return-1;
//                 }
//                 return head.data;
//             }
//         }
//         public static void main(String[] args){
//             Stack s = new Stack();
//             s.push(1);
//             s.push(2);
//             s.push(3);
//             while(!s.isEmpty()){
//                 System.out.println(s.peek());
//                 s.pop();
//             }
//         }
//     }

// stack implementation using java inbuilt stack class  // O(1) for push pop peek

    // import java.util.*;
    // public class StackB {
    //     public static void main(String[] args) {
    //         Stack<Integer> s = new Stack<>();
    //         s.push(1);
    //         s.push(2);
    //         s.push(3);
    //         while (!s.isEmpty()) {
    //             System.out.println(s.peek());
    //             s.pop();
    //         }
    //     }
    // }

    // functions to push at bottom and reverse a stack 

    // import java.util.*;
    // public class StackB {
    //     public static void pushAtBottom(Stack<Integer> s, int data) {   //O(n)
    //         if (s.isEmpty()) {
    //             s.push(data);
    //             return;
    //         }
    //         int top = s.pop();
    //         pushAtBottom(s, data);
    //         s.push(top);
    //     }
    //     public static void reverseStack(Stack<Integer> s) {     //O(n^2)
    //         if (s.isEmpty()) {
    //             return;
    //         }
    //         int top = s.pop();
    //         reverseStack(s);
    //         pushAtBottom(s, top);
    //     }
    //     public static void main(String[] args) {
    //         Stack<Integer> s = new Stack<>();
    //         s.push(1);
    //         s.push(2);
    //         s.push(3);
    //         pushAtBottom(s, 0);
    //         reverseStack(s);
    //         while (!s.isEmpty()) {
    //              System.out.println(s.pop());
    //         }
    //     }
    // }

    // reverse a string using stack    O(n)

    // import java.util.*;
    // public class StackB {
    //     public static String reverseString(String str) {
    //         Stack<Character> s = new Stack<>();
    //         int idx = 0;
    //         while(idx<str.length()){
    //             s.push(str.charAt(idx));
    //             idx++;
    //         }
    //         StringBuilder result = new StringBuilder();
    //         while(!s.isEmpty()){
    //             result.append(s.pop());
    //         }
    //         return result.toString();
    //     }
    //     public static void main(String[] args) {
    //         System.out.println(reverseString("abc"));
    //     }
    // } 

    // find next greater element for each element in an array using stack   O(n)

    // import java.util.*;
    // public class StackB{
    //     public static void main(String args[]){
    //         Stack<Integer>s = new Stack<>();
    //         int arr[]={6,8,0,1,3};
    //         int nxtGreater[]= new int[arr.length];
    //         for(int i=arr.length-1; i>=0; i--){
    //             while(!s.isEmpty()&& arr[s.peek()]<=arr[i]){
    //                 s.pop();
    //             }
    //             if(s.isEmpty()){
    //                 nxtGreater[i]= -1;
    //             }
    //             else{
    //                 nxtGreater[i]=arr[s.peek()];
    //             }
    //             s.push(i);
    //         }
    //         for(int i =0; i<=nxtGreater.length-1; i++){
    //             System.out.print(nxtGreater[i]+ " ");
    //         }
    //         System.out.println();
    //     }
    // }

    //next greater right
    //next greater left
    //next smaller right    
    //next smaller left

// check for Valid parentheses using stack   O(n)

    // import java.util.*;
    // public class StackB{
    //     public static boolean isValid(String str){
    //         Stack<Character> s = new Stack<>();
    //     for(int i=0; i<str.length(); i++){
    //         char ch = str.charAt(i);
    //         // If opening bracket, push to stack
    //         if(ch=='(' || ch=='{' || ch=='['){
    //             s.push(ch);
    //         }
    //         // If closing bracket, check for matching opening bracket
    //         else{
    //             if(s.isEmpty()){
    //                 return false;
    //             }
    //             if((s.peek()=='(' && ch==')') ||   //()
    //             (s.peek()=='{' && ch=='}') ||      //{}
    //             (s.peek()=='[' && ch==']')){       //[] 
    //                 s.pop();
    //             }
    //             else{
    //                 return false;
    //             }
    //         }
    //     }
    //     // If stack is empty, all brackets were balanced
    //         if(s.isEmpty()){
    //             return true;
    //         }
    //         else{
    //             return false;
    //             }
    //     }
    //     public static void main(String args[]){
    //         String str = "({})[]"; //example input
    //         System.out.println(isValid(str));
    //     }
    // } 

// detect duplicate parentheses in an expression using stack   O(n)

    import java.util.*;
    public class StackB{
        public static boolean isDuplicate(String str){
            Stack<Character> s = new Stack<>();
            for(int i=0; i<str.length(); i++){
                char ch = str.charAt(i);
                // closing 
                if(ch==')'){
                    int count =0;
                    while(s.pop()!='('){ 
                        count++;
                    }
                    if(count<1){
                        return true; // duplicate found
                    }
                }
                // opening 
                else{
                    s.push(ch);
                }
            }
            return false; // no duplicates
    }
        public static void main (String args[]){
            String str = "((a-b))";  //true
            String str2 = "(a-b)+(c-d)"; //false
            System.out.println(isDuplicate(str));
            System.out.println(isDuplicate(str2));
        }
    }
    



