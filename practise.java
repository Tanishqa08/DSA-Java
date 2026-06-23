// import java.util.*;

// public class practise {
//     public static int trapWater(int height[]) {
//         int n = height.length;
//         // leftmax
//         int leftmax[] = new int[n];
//         leftmax[0] = height[0];
//         for (int i = 1; i < n; i++) {
//             leftmax[i] = Math.max(leftmax[i - 1], height[i]);
//         }
//         // rightmax
//         int rightmax[] = new int[n];
//         rightmax[n - 1] = height[n - 1];
//         for (int i = n - 2; i >= 0; i--) {
//             rightmax[i] = Math.max(rightmax[i + 1], height[i]);
//         }
//         int trapwater = 0;
//         for (int i = 0; i < n; i++) {
//             int waterlevel = Math.min(leftmax[i], rightmax[i]);
//             trapwater += waterlevel - height[i];
//         }
//         return trapwater;
//     }

//     public static void main(String args[]) {
//         int height[] = { 0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1 };
//         System.out.println(trapWater(height));
//     }
// }

// import java.util.*;
// public class practise{
//     public static void main (String args[]){
//         System.out.println("entered number: " );
//     Scanner sc = new Scanner(System.in);
//     int num = sc.nextInt();
//     System.out.println("reversed number: " + revNum(num));
//     }
//     public static int revNum(int num){
//         int revnum = 0;
//         while(num>0){
//             int ld = num%10;
//             revnum = revnum*10 + ld;
//             num = num/10;
//         }
//         return revnum;
//     }
// }

// this code demonstrates that Java always call-by-value 

// import java.util.*;

// public class practise {
//     public static void main(String args[]) {
//         int n = 10;
//         System.out.println("n before change: " + n);
//         change(n);
//         System.out.println("n after change: " + n);
//     }

//     public static void change(int n) {
//         n = 20;
//         System.out.println("n inside change: " + n);
//     }
// } 


// import java.util.*;
// public class practise{
//     public static void main(String args[]){
//         int n = 3;
//         int fact =1;
//         for(int i = 1; i<=n; i++){
//             fact *= i;
//         }
//         System.out.println(fact);
//     }
// }

// import java.util.*;

// public class practise {
//     public static void main(String args[]) {
//         int n = 5;
//         for (int i = 1; i <= n; i++) {
//             for (int j = 1; j <= n - i + 1; j++) {
//                 System.out.print(j);
//             }
//             System.out.println();
//         }
//     }
// }

//Hollow Rectangle pattern

// import java.util.*;
// public class practise {
//     public static void hollow_rectangle(int rows, int cols) {
//         for (int i = 1; i <= rows; i++) {
//             for (int j = 1; j <= cols; j++) {
//                 if (i == 1 || i == rows || j == 1 || j == cols) {
//                     System.out.print("*");
//                 } else {
//                     System.out.print(" ");
//                 }
//             }
//             System.out.println();
//         }
//     }

//     public static void main(String args[]) {
//         hollow_rectangle(4, 5);
//     }
// }   

//Majority Element by Boyer-Moore Voting Algorithm

import java.util.*;
public class practise {
    public static int majorityElement(int arr[]) {
        int count = 0;
        int ans = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (count == 0) {
                ans = arr[i];
            }
            if (arr[i] == ans) {
                count++;
            } else {
                count--;
            }
        }
        return ans;
    }
    public static void main(String args[]) {
        int arr[] = { 1, 2, 2, 2, 3, 3 };
        System.out.println(majorityElement(arr));
    }
} 