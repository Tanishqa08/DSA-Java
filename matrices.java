// Maximum in a matrix  // time complexity O(n*m)

// import java.util.*;
// public class matrices {
//     public static void maxInMatrix(int matrix[][]) {
//         int max = Integer.MIN_VALUE;
//         for (int i = 0; i < matrix.length; i++) {
//             for (int j = 0; j < matrix[0].length; j++) {
//                 if (matrix[i][j] > max) {
//                     max = matrix[i][j];
//                 }
//             }
//         }
//         System.out.println("The maximum element in the matrix is: " + max);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the number of rows: ");
//         int rows = sc.nextInt();
//         System.out.print("Enter the number of columns: ");
//         int cols = sc.nextInt();

//         int[][] matrix = new int[rows][cols];

//         System.out.println("Enter the elements of the matrix:");
//         for (int i = 0; i < rows; i++) {
//             for (int j = 0; j < cols; j++) {
//                 matrix[i][j] = sc.nextInt();
//             }
//         }
//         System.out.println("The entered matrix is:");
//         for (int i = 0; i < rows; i++) {
//             for (int j = 0; j < cols; j++) {
//                 System.out.print(matrix[i][j] + " ");
//             }
//             System.out.println();
//         }
//         sc.close();
//         maxInMatrix(matrix);
//     }
// }

// Spiral Matrix     // time complexity O(n*m)

// import java.util.*;
// public class matrices {
//     public static void printSpiral(int matrix[][]) {
//         int startRow = 0;
//         int endRow = matrix.length - 1;
//         int startCol = 0;
//         int endCol = matrix[0].length - 1;
//         while (startRow <= endRow && startCol <= endCol) {
//             // top
//             for(int j = startCol; j <= endCol; j++) {
//                 System.out.print(matrix[startRow][j] + " ");
//             }            
//             // right
//             for(int i = startRow+1; i <= endRow; i++) {
//                 System.out.print(matrix[i][endCol] + " ");
//             }
//             // bottom
//             for(int j = endCol-1; j >= startCol; j--) {
//                 if(startRow == endRow) {
//                     break;
//                 }
//                 System.out.print(matrix[endRow][j] + " ");
//             }
//             // left
//             for(int i = endRow-1; i >= startRow+1; i--) {
//                 if(startCol == endCol) {
//                     break;
//                 }
//                 System.out.print(matrix[i][startCol] + " ");
//             }
//             startCol++;
//             startRow++;
//             endCol--;
//             endRow--;   
//         }
//         System.out.println();
//     }
//     public static void main(String[] args) {
//         int matrix[][] = {
//             {1, 2, 3 ,4},
//             {5, 6, 7, 8},
//             {9, 10, 11, 12},
//             {13, 14, 15, 16}
//         };
//         printSpiral(matrix);
//     }
// }

// diagonal sum of a matrix

// import java.util.*;
// public class matrices {
//     public static int diagonalSum(int matrix[][]) {
//         int sum = 0;
//         // for (int i = 0; i < matrix.length; i++) {
//         //     for (int j = 0; j < matrix[0].length; j++) {
//         //         if( i == j) {
//         //             sum += matrix[i][j];
//         //         }
//         //         else if(i+j == matrix.length - 1) {
//         //             sum += matrix[i][j];
//         //         }
//         //     }
//         // }

//         //optimized 

//         for(int i = 0; i<matrix.length; i++){
//             //pd
//             sum += matrix[i][i];
//             //sd
//             if(i!= matrix.length-1-i){
//             sum += matrix[i][matrix.length-1-i];
//             }
//     }  
//     return sum;
// }
//     public static void main(String[] args) {
//         int matrix[][] = {
//                 { 1, 2, 3, 4 },
//                 { 5, 6, 7, 8 },
//                 { 9, 10, 11, 12 },
//                 { 13, 14, 15, 16 }
//         };
//         System.out.println(diagonalSum(matrix));
//     }
// } 

// staircase search in a matrix  

// import java.util.*;
// public class matrices {
//     public static boolean staircaseSearch(int matrix[][], int key) {
//         int row = 0;
//         int col = matrix[0].length - 1;
//         while (row < matrix.length && col >= 0) {
//             if (matrix[row][col] == key) {
//                 System.out.println("key found at (" + row + ", " + col + ")");
//                 return true;
//             } else if (matrix[row][col] > key) {
//                 col--;
//             } else {
//                 row++;
//             }
//         }
//         System.out.println("key not found");
//         return false;
//     }
//     public static void main(String[] args) {
//         int matrix[][] = {
//                 { 10, 20, 30, 40 },
//                 { 15, 25, 35, 45 },
//                 { 27, 29, 37, 48 },
//                 { 32, 33, 39, 50 }
//         };
//         int key = 33;
//         staircaseSearch(matrix, key);
//     }
// } 
