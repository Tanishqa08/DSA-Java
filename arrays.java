// linear search     //time complexity O(n)   

// import java.util.*;
// public class arrays {
//     public static int linearSearch(int numbers[], int key) {
//         for (int i = 0; i < numbers.length; i++) {
//             if (numbers[i] == key) {
//                 return i;
//             }  
//         }
//         return -1;
//     } 
//     public static void main(String[] args) {  
//         int numbers[] = { 11, 24, 33, 42, 54, 93, 56 };
//         int key = 54;
//         int index = linearSearch(numbers, key);
//         if (index == -1) {
//             System.out.println("Element not found"); 
//         } else {
//             System.out.println("Element found at index " + index);
//         }
//     }
// }

// largest element    // time complexity O(n)

// import java.util.*;
// public class arrays {
//     public static int getLargest(int numbers[]) {
//         int largest = Integer.MIN_VALUE;
//         for (int i = 0; i < numbers.length; i++) {
//             if (numbers[i] > largest) {
//                 largest = numbers[i];
//             }
//         }
//         return largest;
//     }             
//     public static void main(String[] args) {
//         int numbers[] = { 11, 24, 33, 42, 54, 93, 56 };
//         System.out.println("Largest value is : " + getLargest(numbers));
//     }
// } 

// binary search code    // time complexity O(log n)
                        
// import java.util.*;
// public class arrays {
//     public static int binarySearch(int numbers[], int key) {
//         int start = 0;
//         int end = numbers.length - 1;
//         // comparisons
//         while (start <= end) { 
//             int mid = (start + end) / 2;
//             if (numbers[mid] == key) { // found
//                 return mid;
//             } else if (numbers[mid] < key) { // right
//                 start = mid + 1;
//             } else {
//                 end = mid - 1; // left
//             }
//         }
//         return -1;
//     }
//     public static void main(String[] args) {
//         int numbers[] = { 2, 4, 6, 8, 10, 12, 14, };
//         int key = 14;
//         System.out.println("Index for key is : " + binarySearch(numbers, key));
//     }
// }

// reverse an array   // time complexity O(n)

// import java.util.*;
// public class arrays {
//     public static void reverse(int numbers[]) {
//         int start = 0;
//         int end = numbers.length - 1;
//         while (start < end) {
//             int temp = numbers[start];
//             numbers[start] = numbers[end];
//             numbers[end] = temp;
//             start++;
//             end--;
//         }
//     }
//     public static void main(String[] args) {
//         int numbers[] = { 2, 4, 6, 8, 10 };
//         reverse(numbers);
//         for (int i = 0; i < numbers.length; i++) {
//             System.out.print(numbers[i] + " ");
//         }
//         System.out.println();
//     }
// }

// print all pairs   // time complexity O(n^2)

// import java.util.*;
// public class arrays {
//     public static void printPairs(int numbers[]) {
//         int tp = 0;
//         for (int i = 0; i < numbers.length; i++) {
//             int curr = numbers[i];
//             for (int j = i + 1; j < numbers.length; j++) {
//                 System.out.print("(" + curr + "," + numbers[j] + ") ");
//                 tp++;
//             }
//             System.out.println();
//         }
//         System.out.println("Total pairs are : " + tp);
//     }
//     public static void main(String[] args) {
//         int numbers[] = { 2, 4, 6, 8, 10 };
//         printPairs(numbers);
//     }
// }

// print all subarrays  // time complexity O(n^3)

// import java.util.*;

// public class arrays {                 
//     public static void printSubarrays(int numbers[]) {
//         int ts = 0;
//         for (int i = 0; i < numbers.length; i++) {
//             int start = i;
//             for (int j = i; j < numbers.length; j++) {
//                 int end = j;
//                 for (int k = start; k <= end; k++) {
//                     System.out.print(numbers[k] + " ");
//                 }
//                 ts++;
//                 System.out.println();
//             }
//             System.out.println();
        
//         }
//         System.out.println("Total subarrays are : " + ts);
//     }
//     public static void main(String[] args) {
//         int numbers[] = { 2, 4, 6, 8, 10 };
//         printSubarrays(numbers);
//     }
// }
 
// maximum subarray sum BY BRUTE FORCE   // time complexity O(n^3)

// import java.util.*;  
// public class arrays {
//     public static void maxSubarraysum(int numbers[]) {
//         int currsum = 0;
//         int maxsum = Integer.MIN_VALUE;
//         for (int i = 0; i < numbers.length; i++) {
//             int start = i;
//             for (int j = i; j < numbers.length; j++) {
//                 int end = j;
//                 currsum = 0;
//                 for (int k = start; k <= end; k++) {
//                     currsum += numbers[k];
//                 }
//                 System.out.println(currsum + " ");
                
//                 if (currsum > maxsum) {
//                     maxsum = currsum;
//                 }
//             }
//         }
//         System.out.println("Maximum sum is : " + maxsum);
//     }
//     public static void main(String[] args) {
//         int numbers[] = { 2, 4, 6, 8, 10 };
//         maxSubarraysum(numbers);
//     }
// } 

// maximum subarray sum BY USING PREFIX SUM   // time complexity O(n^2)

import java.util.*;
public class arrays {
    public static void maxSubarraysum(int numbers[]) {
        int currsum = 0;
        int maxsum = Integer.MIN_VALUE;
        int prefix[] = new int[numbers.length];
        prefix[0] = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            prefix[i] = prefix[i - 1] + numbers[i];
        }
        for (int i = 0; i < numbers.length; i++) {
            int start = i;
            for (int j = i; j < numbers.length; j++) {
                int end = j;
                currsum = 0;

                if (start == 0) {
                    currsum = prefix[end];
                } else {
                    currsum = prefix[end] - prefix[start - 1];
                }
                if (currsum > maxsum) {
                    maxsum = currsum;
                }
            }
        }
        System.out.println("Maximum sum is : " + maxsum);
    }
    public static void main(String[] args) {
        int numbers[] = { 2, 4, 6, 8, 10 };
        maxSubarraysum(numbers);
    }
}


// maximum subarray sum BY KADANE'S ALGORITHM    // time complexity O(n)

// import java.util.*;
// public class arrays {
//     public static void kadanes(int numbers[]) {
//         int cs = 0;
//         int ms = Integer.MIN_VALUE;
//         for (int i = 0; i < numbers.length; i++) {
//             cs += numbers[i];
//             if (cs < 0) {
//                 cs = 0;
//             }
//             ms = Math.max(ms, cs);
//         }
//         System.out.println("Maximum sum is : " + ms);
//     }
//     public static void main(String[] args) {
//         int numbers[] = {-2, -3, 4, -1, -2, 1, 5, -3};
//         kadanes(numbers);
//     }
// }

// calculate TRAPPED RAINWATER    // time complexity O(n)

// import java.util.*;
// public class arrays {
//     public static int trappedRainwater(int height[]) {
//         int n = height.length;
//         // calculate leftmax boundary - array
//         int leftmax[] = new int[n];
//         leftmax[0] = height[0];
//         for (int i = 1; i < n; i++) {
//             leftmax[i] = Math.max(leftmax[i - 1], height[i]);
//         }
//         // calculate rightmax boundary - array
//         int rightmax[] = new int[n];
//         rightmax[n - 1] = height[n - 1];
//         for (int i = n - 2; i >= 0; i--) {
//             rightmax[i] = Math.max(rightmax[i + 1], height[i]);
//         }
//         int trapwater = 0;
//         // loop
//         for (int i = 0; i < n; i++) {
//             // waterlevel = min(leftmax,rightmax)
//             int waterlevel = Math.min(leftmax[i], rightmax[i]);
//             // calculate trapwater
//             trapwater += waterlevel - height[i];
//         }
//         return trapwater;
//     }
//     public static void main(String[] args) {
//         int height[] = { 4, 2, 0, 6, 3, 2, 5 };
//         System.out.println(trappedRainwater(height));
//     }
// }

// buy and sell stocks problem  // time complexity O(n)

// import java.util.*;
// public class arrays {
//     public static int buyAndSellStocks(int price[]) {
//         int buyprice = Integer.MAX_VALUE;
//         int maxprofit = 0;
//         for (int i = 0; i < price.length; i++) {
//               if (buyprice < price[i]) {
//                 int profit = price[i] - buyprice;
//                 maxprofit = Math.max(maxprofit, profit);
//             }
//             else {
//                 buyprice = price[i];
//             }
//         }
//         return maxprofit;
//     }
//     public static void main(String[] args) {
//         int price[] = { 3, 2, 5, 1, 6, 9 };
//         System.out.println(buyAndSellStocks(price));
//     }
// } 

// contains duplicate element or not in an array   // time complexity O(n^2)

// import java.util.*;
// public class arrays {
//     public static boolean containsDuplicate(int numbers[]) {
//         for (int i = 0; i < numbers.length; i++) {
//             for (int j = i + 1; j < numbers.length; j++) {
//                 if (numbers[i] == numbers[j]) {
//                     return true;
//             }
//         }
//     }
//         return false;
//     }
//     public static void main(String[] args) {
//         int numbers[] = { 2, 4, 5, 5, 6 };
//         System.out.println(containsDuplicate(numbers));
//     }
// }

// rotated array search problem   // time complexity O(log n)

// import java.util.*;
// public class arrays {
//     public static int rotatedArray(int nums[], int key) {
//         int start = 0;
//         int end = nums.length - 1;
//         while (start <= end) {
//             int mid = (start + end) / 2; 
//             if (key == nums[mid]) {
//                 return mid;
//             }
//             if (nums[start] <= nums[mid]) {
//                 if ((key < nums[mid]) && (key >= nums[start])) {
//                     end = mid - 1;
//                 } else {
//                     start = mid + 1;
//                 }
//             } else {
//                 if ((key > nums[mid]) && (key <= nums[end])) {
//                     start = mid + 1;
//                 } else {
//                     end = mid - 1;
//                 }
//             }
//         }
//         return -1;
//     }
//     public static void main(String args[]) {
//         int nums[] = { 3, 4, 5, 6, 0, 1, 2 };
//         int key = 0;
//         System.out.println(rotatedArray(nums, key));
//     }
// } 












