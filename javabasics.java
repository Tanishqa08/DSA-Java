//if-else statements                                                
// import java.util.*;                        
// check if a number is prime or not           O(sqrt(n))       
// import java.util.*;
// public class javabasics {         
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//   
//         if (n == 2) {
//             System.out.println("n is prime");
//         } else {
//             boolean isprime = true;
//             for (int i = 2; i <= (int) Math.sqrt(n); i++) {
//                 if (n % i == 0) {
//                     isprime = false;
//                     break; // n is a multiple of i (i not equal to 1 or n)
//                 }
//             }
//             if (isprime == true) {
//                 System.out.println(n + " is prime");
//             } else{
//                 System.out.println(n + " is not prime");
//             }
//         }
//     }
// }

// check if a year is leap year or not          O(1)

// import java.util.*;
// public class javabasics {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the year: ");
//         int year = sc.nextInt();
//         if ((year % 4 == 0) && (year % 100 != 0 || year % 400 == 0)) {
//             System.out.println(year + " is a leap year");
//         } else {
//             System.out.println(year + " is not a leap year");
//         }
//     }
// }

// loops 
// sum of even and odd numbers                O(n)

// import java.util.*;
// public class javabasics {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int oddsum = 0;
//         int evensum = 0;
//         System.out.println("Enter numbers (0 to stop):");

//         while (true) {
//             int num = sc.nextInt();
//             if (num == 0) {
//                 break; // stop the loop if input is 0
//             }
//             if (num % 2 == 0) {
//                 evensum += num;
//             } else {
//                 oddsum += num;
//             }
//         }
//         System.out.println("Sum of even numbers: " + evensum);
//         System.out.println("Sum of odd numbers: " + oddsum);
//     }
// }

// find the factorial of a number            O(n)

// import java.util.*;
// public class javabasics {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int factorial = 1;
//         for (int i = 1; i <= n; i++) {
//             factorial *= i;
//         }
//         System.out.println(factorial);
//     }
// }

// find the table of a number                O(n)

// import java.util.*;
// public class javabasics {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter a number: ");
//         int n = sc.nextInt();
//         for(int i=n; i<=n*10; i+=n){
//             System.out.println(i);
//         }
//     } 
// }

// functions 
// to find the binomial coefficient       O(n) (using factorial function)

// import java.util.*;
// public class javabasics {
//     public static int bincoeff(int n, int r) {
//     int fact_n = fact(n);
//     int fact_r = fact(r);
//     int fact_nmr = fact(n - r);
//     return (fact_n / (fact_r * fact_nmr));
//     }
//     public static int fact(int n) {
//         int fact = 1;
//         for (int i = 1; i <= n; i++) {
//             fact *= i;
//         }
//         return fact;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int r = sc.nextInt();
//         System.out.println(bincoeff(n,r));
//     }
// }

// function overloading 

// import java.util.*;
// public class javabasics {
//     public static int sum(int a, int b) {
//         return a + b;
//     }
//     public static int sum(int a, int b,int c) {
//         return a + b + c;
//     }
//     public static float sum(float a, float b) {
//         return a + b;
//     }
//     public static void main(String[] args) {
//         System.out.println(sum(10, 20));
//         System.out.println(sum(10, 20, 30));
//         System.out.println(sum(10.5f, 20.5f));
//     } 
// }

// prime number check                         O(sqrt(n))

// import java.util.*;
// public class javabasics {
//     public static boolean isprime(int n) {
//         if (n == 2) {
//             return true;
//         } 
//         for (int i = 2; i <= Math.sqrt(n); i++) {
//             if (n % i == 0) {
//                 return false; 
//             }
//         }
//         return true;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         System.out.println(isprime(n));
//     }
// }

// binary to decimal                        O(n)

// import java.util.*;
// public class javabasics {
//     public static void bintodec(int binnum) {
//         int num = binnum;
//         int decnum = 0;
//         int pow = 0;
//         while (binnum > 0) {
//             int ld = binnum % 10;
//             decnum += ld * (int) Math.pow(2, pow);
//             pow++;
//             binnum = binnum / 10;
//         }
//         System.out.println(num + " in decimal is " + decnum);
//     }
//     public static void main(String[] args) {
//         bintodec(10111);
//     }
// }

// decimal to binary           

// import java.util.*;
// public class javabasics {
//     public static void dectobin(int decnum) {
//         int num = decnum;
//         int binnum = 0;
//         int pow = 0;
//         while (decnum > 0) {
//             int rem = decnum % 2;
//             binnum += rem * (int) Math.pow(10, pow);
//             pow++;
//             decnum = decnum / 2;
//         }
//         System.out.println(num + " in binary is " + binnum);
//     }
//     public static void main(String[] args) {
//         dectobin(32);
//     }
// }

//palindrome check

// import java.util.*;
// public class javabasics {
//     public static void ispalindrome(int num) {
//         int temp = num;
//         int revnum = 0;
//         while (num > 0) {
//             int ld = num % 10;
//             revnum = revnum * 10 + ld;
//             num = num / 10;
//         }
//         if (revnum == temp) {
//             System.out.println(temp + " is a palindrome");
//         } else {
//             System.out.println(temp + " is not a palindrome");
//         }
//     } 
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         ispalindrome(num);
//     }
// }

// sum of digits

// import java.util.*;
// public class javabasics {
//     public static void sumofdig(int num) {
//         int sum = 0;
//         while (num > 0) {
//             int ld = num % 10;
//             sum += ld;
//             num = num / 10;
//         }
//         System.out.println(sum);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         sumofdig(num);
//     }
// } 














