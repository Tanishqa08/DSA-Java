import java.util.*;

public class bitmanipulation {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter two numbers:");
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // System.out.println("Bitwise AND: " + (a & b));
        // System.out.println("Bitwise OR: " + (a | b));
        // System.out.println("Bitwise XOR: " + (a ^ b));
        // System.out.println("Left Shift: " + (a << 1));
        // System.out.println("Right Shift: " + (a >> 1));
        
        // System.out.println("Enter a number to check odd or even:");
        // int n = sc.nextInt();
        // oddOrEven(n);

    //     GetIthBit(8,2);

    //     SetIthBit(10,2);

        // ClearIthBit(8, 3);

    //   UpdateIthBit(10, 2, 1);

       System.out.println(clearbits(15, 2));
    }

    // public static void oddOrEven(int n) {
    //     if ((n & 1) == 0) {
    //         System.out.println(n + " is even.");
    //     } else {
    //         System.out.println(n + " is odd.");
    //     }
    // }

//     public static void GetIthBit(int n, int i) {
//         int bitMask = 1 << i;
//         if ((n & bitMask) == 0) {
//             System.out.println("The " + i + "th bit is 0.");
//         } else {
//             System.out.println("The " + i + "th bit is 1.");
//         }
//     }

    // public static void SetIthBit(int n, int i) {
    //     int bitMask = 1 << i;
    //     int newNumber = n | bitMask;
    //     System.out.println("New number after setting the " + i + "th bit: " + newNumber);
    // }
    
//     public static int ClearIthBit(int n, int i) {
//         int bitMask = ~(1 << i);
//         int newNumber = n & bitMask;
//         System.out.println("New number after clearing the " + i + "th bit: " + newNumber);
//         return newNumber;
//     }

//     public static void UpdateIthBit(int n, int i, int newBit) {
//         n = ClearIthBit(n, i);
//         int bitMask = newBit << i;
//         int newNumber = n | bitMask;
//         System.out.println("New number after updating the " + i + "th bit: " + newNumber);
//     }
   
      public static int clearbits(int n, int i) {
          int bitMask = (~0) << i;
          return n & bitMask;
      }
    }