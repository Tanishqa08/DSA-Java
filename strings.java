// Palindrome Check 

// import java.util.*;
// public class strings {
// public static boolean isPalindrome(String str) {
//     for (int i = 0; i < str.length() / 2; i++) {
//         int n = str.length() - 1;
//         if (str.charAt(i) != str.charAt(n-i)) {
//             return false;
//         }
//     }
//     return true;
// }
//     public static void main(String[] args) {
//         String str = "racecar";
//         System.out.println(isPalindrome(str));
//     }
// }

// Shortest Path Calculation using String Directions (North, South, East, West) 

// import java.util.*;
// public class strings {
//     public static float getShortestPath(String path) {
//         int x=0, y=0;
//         for(int i=0; i<path.length(); i++) {
//             char dir = path.charAt(i);
//             if(dir == 'N') {
//                 y++;
//             } else if(dir == 'S') {
//                 y--;
//             }   else if(dir == 'E') {
//                 x++;
//             } else if(dir == 'W') {
//                 x--;
//             }
//         }
//         return (float)Math.sqrt(x*x + y*y);
//     }
//     public static void main(String[] args) {
//         String path = "WNEENESENNN";
//         System.out.println(getShortestPath(path));
//     }
// }

// Largest String in an Array

// import java.util.*;
// public class strings{
//     public static void main(String[]args){
//         String fruits[] = {"apple", "mango", "banana"};
//         String largest = fruits[0];
//         for(int i=1; i<fruits.length; i++){
//            if(largest.compareTo(fruits[i])<0){
//             largest = fruits[i];
//            }
//         }
//         System.out.println(largest);
//     }
// }

// Print all the characters from a to z using StringBuilder

// import java.util.*;
// public class strings{
//     public static void main(String[]args){
//         StringBuilder sb = new StringBuilder("");
//         for(char ch= 'a'; ch<='z'; ch++){
//             sb.append(ch);
//         }
//         System.out.println(sb);
//     }
// }

// Capitalize the first letter of each word in a String 

// import java.util.*;
// public class strings {
//     public static String toUpperCase(String str) {
//         StringBuilder sb = new StringBuilder("");
//         char ch = Character.toUpperCase(str.charAt(0));
//         sb.append(ch);
//         for(int i=1; i<str.length(); i++) {
//             if(str.charAt(i) == ' ' && i<str.length()-1) {
//                 sb.append(str.charAt(i));
//                 i++;
//                 sb.append(Character.toUpperCase(str.charAt(i)));
//             } else {
//                 sb.append(str.charAt(i));
//             }
//         }
//         return sb.toString();
//     }
//     public static void main(String[] args) {
//         String str = "hi i am tanishqa";
//         System.out.println(toUpperCase(str));
//     }
// }

// String Compression

import java.util.*;
public class strings {
    public static String compress(String str){
       String newStr = "";
       for(int i = 0; i<str.length(); i++){
        Integer count = 1;
        while(i<str.length()-1 && str.charAt(i)== str.charAt(i+1)){
            count++;
            i++;
        }
            newStr+= str.charAt(i);
            if(count>1){
                newStr+= count.toString();
            }
       }
         return newStr;
    }
    public static void main(String[] args) {
        String str = "aaabbcccdd";
        System.out.println(compress(str));
        
    } 
}