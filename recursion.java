// import java.util.*;
// public class recursion {
//     public static void printDecreasing(int n) {
//         if (n == 1) {
//             System.out.println(n);
//             return;
//         }
//         System.out.println(n);
//         printDecreasing(n - 1);
//     }

//     public static void printIncreasing(int n) {
//         if (n == 1) {
//             System.out.println(n);
//             return;
//         }
//         printIncreasing(n - 1);
//         System.out.println(n);
//     }

//     public static int fact(int n){
//         if(n==0){
//             return 1;
//         }
//         int fnm1 = fact(n-1);
//         int fn = n * fact(n-1);
//         return fn;
//     }

//     public static int sums(int n){
//         if(n==1){
//             return 1;
//         }
//         int sum = sums(n-1);
//         int sumofn = n + sums(n-1);
//         return sumofn;

//     }
//     public static void main(String args[]) {
//         int n = 5;
//         printDecreasing(n);
//         printIncreasing(n);
//         System.out.println(fact(5));
//         System.out.println(sums(5));
//     }
// }

// FIBONACCI NUMBER

// import java.util.*;
// public class recursion {
//     public static int fib(int n) {
//         if (n == 1 || n == 0) {
//             return n;
//         }
//         int n1 = fib(n - 1);
//         int n2 = fib(n - 2);
//         int fn = n1 + n2;
//         return fn;
//     }
//     public static void main(String args[]) {
//         System.out.println(fib(5));
//     }
// }

// check if an array is sorted or not 
// t.c = O(n) , s.c = O(n)  due to function call stack

// import java.util.*;
// public class recursion{
//     public static boolean isSorted(int arr[], int i){
//         if (i == arr.length-1){
//             return true;
//         }
//        if ( arr[i] > arr[i+1]){
//         return false;
//        }
//        return isSorted(arr,i+1);
//     }
//     public static void main (String args[]){
//         int arr [] = {1,2,3,4,5};
//         System.out.println(isSorted(arr,0));
//     }
// } 

// first and last occurence of an element in an array using recursion

// import java.util.*;
// public class recursion{
//     public static int firstOccurence(int arr[], int key , int i){
//         if(i == arr.length){
//             return -1;
//         }
//         if(arr[i]==key){
//             return i;
//         }
//         return firstOccurence(arr, key , i+1);
//     }

//     public static int lastoccurence(int arr[], int key , int i){
//         if(i == arr.length){
//             return -1;
//         }
//         int isFound = lastoccurence(arr, key , i+1);
//         if(isFound == -1 && arr[i]==key){
//             return i;
//         }
//         return isFound;
//     }

//     public static void main(String args[]){
//         int arr [] = {2,3,5,6,7,5,5};
//         int key = 5;
//         System.out.println(firstOccurence(arr, key , 0));
//         System.out.println(lastoccurence(arr, key , 0));
//     }
// } 

// calculate x^n using recursion and optimized recursion

// import java.util.*;

// public class recursion {
//     public static void main(String args[]) {
//         System.out.println(power(2, 10));
//         System.out.println(optimizedPower(2, 5));
//     }
//     public static int power(int x, int n) {     // O(n)
//         if (n == 0) {
//             return 1;
//         }
//         return x * power(x, n - 1);
//     }
//     public static int optimizedPower(int x, int n) {    // O(log n)
//         if (n == 0) {
//             return 1;
//         }
//         int m = optimizedPower(x, n / 2);
//         int halfpowersq = m * m;
//         if (n % 2 != 0) {
//             halfpowersq = x * m * m;
//         }
//         return halfpowersq;
//     }
// }

// TILING PROBLEM

// import java.util.*;
// public class recursion{
//     public static void main (String args[]){
//         System.out.println(tilingProblem(4)); //n=4 length of 2*n board
//     }
//     public static int tilingProblem(int n){  // 2*n board and 2*1 tiles
//         // base case
//         if(n==0|| n==1){
//             return 1;
//         }
//         // horizontal case
//         // int nm1 = tilingProblem(n-1);
//         // // vertical choice
//         // int nm2 = tilingProblem(n-2);
//         // int totalWays = nm1 + nm2;
//         return tilingProblem(n-1) + tilingProblem(n-2);
//     }
// } 

// FRIENDS PAIRING PROBLEM

// import java.util.*;
// public class recursion {
//     public static void main(String args[]) {
//         System.out.println(friendsPairing(3));
//     }
//     public static int friendsPairing(int n) {
//         if (n == 1 || n == 2) {
//             return n;
//         }
//         return friendsPairing(n - 1) + (n - 1) * friendsPairing(n - 2);
//     }
// }

// REMOVE DUPLICATES FROM A STRING USING RECURSION

// import java.util.*;
// public class recursion {
//     public static void removeDuplicates(String str, StringBuilder newstr, int idx, boolean map[]) {
//         if (idx == str.length()) {
//             System.out.println(newstr);
//             return;
//         }
//         char currChar = str.charAt(idx);
//         if (map[currChar - 'a'] == true) {
//             removeDuplicates(str, newstr, idx + 1, map);
//         } else {
//             map[currChar - 'a'] = true;
//             removeDuplicates(str, newstr.append(currChar), idx + 1, map);
//         }
//     }
//     public static void main(String args[]) {
//         removeDuplicates("tannishqaqh", new StringBuilder(""), 0, new boolean[26]);
//     }
// }

// PRINT ALL BINARY STRINGS WITH NO CONSECUTIVE 1'S  

// import java.util.*;
// public class recursion {
//     public static void printBinStrings(int n, int lastplace, String str) {
//         if (n == 0) {
//             System.out.println(str);
//             return;
//         }
//         printBinStrings(n - 1, 0, str + "0");   // place 0 at last place
//         if (lastplace == 0) {      // last place is 0 then only we can place 1
//             printBinStrings(n - 1, 1, str + "1");
//         }
//     }
//     public static void main(String args[]) {
//         printBinStrings(3, 0, "");
//     }
// }  




// import java.util.*;
// public class recursion {
//     public static void allocc(int arr [], int key, int idx) {
//         if(idx==arr.length){
//             return; 
//         }
//         if(arr[idx]== key){
//              System.out.print(idx+" ");
//         }
//         allocc(arr, key, idx+1);
//     }
//     public static void main(String args[]) {
//         int arr[] = { 4, 2, 2, 8, 9, 5, 2, 6 };
//         int key = 2;
//        allocc(arr,key,0); 
//     }
// } 

// import java.util.*;
// public class recursion {
//     public static void main(String args[]) {
//         printDigits(1708);
//     }
//     public static void printDigits(int num) {
//         String digits[] = { "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine" };
//         if (num == 0) {
//             return;
//         }
//         int lastdigit = num % 10;
//         printDigits(num / 10);
//         System.out.print(digits[lastdigit] + " ");
//     }
// }

// import java.util.*;
// public class recursion{
//     public static void main(String args[]){
//            System.out.println(strlength("tanishqa"));
//     }
//     public static int strlength(String str){
//         if( str.length()==0){
//             return 0;
//         }
//        return strlength(str.substring(1))+1;
//     }
// } 



import java.util.*;
public class recursion {
    public static void main(String args[]) {
        substringCount("abbaaab");
    }
    public static void substringCount(String str) {
        int n = str.length();
        if (n == 0) {
            return;
        }
        int count = 0;
        String strs = str.substring(0, n - 1);
        if (strs.charAt(0) == strs.charAt(n - 1)) {
            count++;
        }
        System.out.println(count);
    }
}  




















