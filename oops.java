// Getter and Setter methods and use of 'this' keyword and public/private access modifiers

// public class oops {
//     public static void main(String[] args) {
//         Pen p1 = new Pen(); // Object creation of class Pen
//         p1.setColor("Blue");
//         p1.setTip(5);
//         p1.setColor("Yellow");
//         System.out.println(p1.getColor());
//         System.out.println(p1.getTip());
//     }
// }

// class Pen {
//    private String color;
//    private int tip;
//     String getColor() {
//         return this.color;
//     }
//     int getTip() {
//         return this.tip;
//     }
//     void setColor(String newColor) {
//         color = newColor;
//     }
//     void setTip(int newTip) {
//         tip = newTip;
//     }
// }

// CONSTRUCTORS 

// public class oops {
//     public static void main(String[] args) {
//         // Object creation of class Student and
//         // passing values to the parameterized constructor
//         Student s1 = new Student("tanishqa", 100);
//         s1.marks[0] = 90;
//         s1.marks[1] = 85;
//         s1.marks[2] = 95;
//         System.out.println(s1.name + " " + s1.roll);

//         Student s2 = new Student("rahul", 101);
//         System.out.println(s2.name + " " + s2.roll);

//         Student s3 = new Student("Ankit");
//         System.out.println(s3.name);

//         Student s4 = new Student(123);
//         System.out.println(s4.roll);

//         Student s5 = new Student();  // non parameterized constructor

//         Student s6 = new Student(s1); // copy constructor 
//         s6.password = "abcd"; // we can access password here because we are in same package

//         s1.marks[0] = 100; // changing marks of s1

//         System.out.println(s6.marks[0]); // if shallow copy constructor is used then it will print 100
//                                                 // if deep copy constructor is used then it will print 90
//                                                 // because we copied the values of marks array in deep copy constructor
//                                                 // and not the reference

//     }
// }

// class Student {
//     String name;
//     int roll;
//     String password ;
//     int marks[];

// // shallow copy constructor
// //    Student(Student s1) {
// //         marks = new int[3];
// //         this.name = s1.name;
// //         this.roll = s1.roll;
// //         this.marks = s1.marks;
// //     }

// // deep copy constructor
//     Student(Student s1) {
//         marks = new int[3];
//         this.name = s1.name;
//         this.roll = s1.roll;
//         for(int i=0; i<marks.length; i++) {
//             this.marks[i] = s1.marks[i];
//         }
//     }

//     Student(String name, int roll) { // Parameterized Constructor
//         marks = new int[3];
//         this.name = name;
//         this.roll = roll;
//     }

//     Student(String name) { 
//         this.name = name;
//     }

//     Student(int roll) { 
//         this.roll = roll;
//     }

//     Student() {              // non parameterized constructor
//         System.out.println("Constructor called...");
//     }
// }

// public class oops {
//     public static void main(String[] args) {
//         Fish f1 = new Fish();
//         f1.color = "golden";
//         f1.fins = 4;
//         System.out.println(f1.color);
//         System.out.println(f1.fins);
//         f1.eat();
//         f1.sleep();
//         f1.swim();
//     }
// }

// // Single Inheritance 

// // base class / parent class 
// class Animal{
//     String color;
//     void eat(){
//         System.out.println("eating...");
//     }
//     void sleep(){
//         System.out.println("sleeping...");
//     }
// }  

// // derived class / child class / sub class 
// class Fish extends Animal{
//     int fins;
//     void swim(){
//         System.out.println("swimming...");
//     }
// }

// Abstraction using abstract class and abstract methods

// we cannot create object of abstract class
// Animal a = new Animal(); // this will give error
// we can create reference of abstract class
// Animal a; // this is valid
// we can create object of derived class and refer it to base class reference
// Animal a = new Horse(); // this is valid

// public class oops {
//         public static void main(String[] args){
//             Horse h1 = new Horse();
//             h1.eat();
//             h1.walk();
//             System.out.println(h1.color);
//         }
// }

// abstract class Animal{
//     String color;
//     Animal(){
//         System.out.println("Animal constructor called");
//         color = "brown";
//     }
//     void eat(){
//         System.out.println("eating...");
//     }
//     abstract void walk(); // abstract method
// }

// class Horse extends Animal{
//     Horse(){
//         System.out.println("Horse constructor called");  // this will call the constructor of Animal class first
//                                                            // then it will call the constructor of Horse class
//         this.color = "black";                              // this keyword is used to refer to the current object
//     }
//     void changeColor(){ 
//         this.color = "black";
//     }
//     void walk(){
//         System.out.println("walking on 4 legs");
//     }
// }

// class Chicken extends Animal{
//     void walk(){
//         System.out.println("walking on 2 legs");
//     }
// }

// Interface in Java

// we can achieve 100% abstraction using interface
// we cannot create object of interface
// we can create reference of interface
// we can create object of class that implements interface
// we can create reference of class that implements interface   

//  public class oops {
//     public static void main(String[] args) {
//         queen q = new queen();
//         q.moves();

//         rook r = new rook();
//         r.moves();

//         bishop b = new bishop();
//         b.moves();

//         B b1 = new B();
//         b1.meth1();
//         b1.meth2();
//         b1.moves();
//     }
// }

//     interface ChessPlayer{
//         void moves(); // abstract method
//     }

//     class queen implements ChessPlayer{
//         public void moves(){
//             System.out.println("Queen moves in all directions");
//         }
//     }

//     class rook implements ChessPlayer{
//         public void moves(){
//             System.out.println("Rook moves in straight lines");
//         }        
//     }

//     class bishop implements ChessPlayer{
//         public void moves(){
//             System.out.println("Bishop moves in diagonals");
//         }        
//     }

//     // multiple inheritance using interfaces

//     interface A{
//         void meth1();
//         void meth2();
//     }

//     class B implements A , ChessPlayer{ // multiple inheritance is not possible with classes but it is possible with interfaces
//         public void meth1(){
//             System.out.println("meth1");
//         }
//         public void meth2(){
//             System.out.println("meth2");
//         }
//         public void moves(){
//             System.out.println("moves");
//         }
        
//     }
  
// static and non-static variables

public class oops {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.schoolName = "ABC School"; 

        Student s2 = new Student();
        System.out.println(s2.schoolName); // prints "ABC School" because schoolName is static variable

        Student s3 = new Student();
        s3.schoolName = "XYZ School"; // changing static variable using s3
        System.out.println(s1.schoolName); // prints "XYZ School" because static variable is shared among all instances
    }
}
class Student {
    String name;
    int roll;

    static String schoolName; // static variable

    void setName(String name) {
        this.name = name;
    }
    String getName() {
        return name;
    }
} 





