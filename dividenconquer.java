// import java.util.*;

// public class dividenconquer {
//     public static void mergeSort(int arr[], int si, int ei) {
//         if (si >= ei) {
//             return;
//         }
//         int mid = si + (ei - si) / 2;
//         mergeSort(arr, si, mid); // left part
//         mergeSort(arr, mid + 1, ei); // right part

//         merge(arr, si, mid, ei);
//     }

//     public static void merge(int arr[], int si, int mid, int ei) {
//         int temp[] = new int[ei - si + 1];
//         int i = si; // idx for left sorted part
//         int j = mid + 1; // idx for right sorted part
//         int k = 0; // idx for temp array

//         while (i <= mid && j <= ei) {
//             if (arr[i] < arr[j]) {
//                 temp[k] = arr[i];
//                 i++;
//             }
//             if (arr[i] > arr[j]) {
//                 temp[k] = arr[j];
//                 j++;
//             }
//             k++;
//         }
//         // for leftover elements of left sorted part
//         while (i <= mid) {
//             temp[k++] = arr[i++];
//         }
//         // for leftover elements of right sorted part
//         while (j <= ei) {
//             temp[k++] = arr[j++];
//         }
//         // copy temp to original array
//         for (k = 0, i = si; k < temp.length; k++, i++) {
//             arr[i] = temp[k];
//         }
//     }

//     public static void printArray(int arr[]) {
//         for (int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i] + " ");
//         }
//     }

//     public static void main(String args[]) {
//         int arr[] = { 2, 5, 6, 7, 9, 1, };
//         mergeSort(arr, 0, arr.length - 1);
//         printArray(arr);
//     }
// }

import java.util.*;

public class dividenconquer{
    public static void printArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main (String args[]){
        int arr[]={5,8,4,6,9,3,1};
        quickSort(arr,0,arr.length-1);
        printArr(arr);
    }
    public static void quickSort(int arr[], int si, int ei){
        if(si>=ei){
            return;
        }
        int pivotIdx = partition(arr,  si,  ei);
        quickSort(arr, si, pivotIdx-1);
        quickSort(arr,pivotIdx+1,ei );
    }
    public static int partition(int arr[], int si, int ei){
       int pivot = arr[ei];
       int i = si - 1;
       for (int j = si; j <= ei - 1; j++) {
           if (arr[j] <= pivot) {
               i++;
               int temp = arr[j];
               arr[j] = arr[i];
               arr[i] = temp;
           }
       }
       i++;
       int temp = arr[ei];
       arr[ei] = arr[i];
       arr[i] = temp;
       return i;
    }
} 

// import java.util.*;

// public class dividenconquer {
//     public static void main(String args[]) {
//         int arr[] = { 4, 5, 6, 7, 0, 1, 2 };
//         int target = 0;
//         int tarIdx = search(arr, target, 0, arr.length - 1);
//         System.out.println(tarIdx);
//     }
//     public static int search(int arr[], int target, int si, int ei) {
//         // base case
//         if (si > ei) {
//             return -1;
//         }
//         int mid = si + (ei - si) / 2;
//         if (target == arr[mid]) {
//             return mid;
//         }
//         // case1
//         if (arr[si] < arr[mid]) {
//             // case a
//             if (arr[si] <= target && target <= arr[mid]) {
//                 return search(arr, target, 0, mid-1);
//             }
//             //case b
//             else {
//                 return search(arr, target, mid+1, arr.length - 1);
//             }
//         }
//         // case2
//         else {
//             //case c
//             if(arr[mid]<=target && target <=arr[ei]){
//                 return search(arr, target, mid+1, ei);
//             }
//             //case d
//             else{
//                 return search(arr, target, si, mid-1);
//             }

//         }
//     }
// }