// abstract class Shape {
// public static void printWelcome() {
//     System.out.println("Welcome to the Shape Program!");
// }
// public final void displayType(String type) {
//     System.out.println("Type of Shape: " + type);
// }
//     abstract double calculateArea();
//     abstract void draw();
// }

// class Circle extends Shape {
//     double radius;

//     Circle(double radius) {
//         this.radius = radius;
//     }

//     @Override
//     double calculateArea() {
//         return 3.14 * radius * radius;
//     }

//     @Override
//     void draw() {
//         System.out.println("Drawing a Circle");
//     }
// }

// public class Revision {
//     public static void main(String[] args) {

//         Shape.printWelcome();  

//         Shape shape = new Circle(5.0); 

//         shape.displayType("Circle");    // Final method
        
//         shape.draw();                   
//         System.out.println("Area: " + shape.calculateArea());  
//     }
// }

// interface question ##############################################$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$
// interface Switchable {
//     void turnOn();
//     void turnOff();
// }

// interface Adjustable {
//     void increaseLevel();
// }

// interface Lamp {
//     void changeColor(String color);
// }

// class SmartLamp implements Lamp {
//     private boolean isOn;
//     private int level; 
//     private String color;

//     SmartLamp() {
//         this.isOn = false;
//         this.level = 0;
//         this.color = "White";
//     }

//     // @Override
//     public void turnOn() {
//         isOn = true;
//         System.out.println("Lamp is ON");
//     }

//     // @Override
//     public void turnOff() {
//         isOn = false;
//         System.out.println("Lamp is OFF");
//     }

//     // @Override
//     public void increaseLevel() {
//         if (level < 10) {
//             level++;
//             System.out.println("Brightness increased to: " + level);
//         } else {
//             System.out.println("Brightness is already at MAX level!");
//         }
//     }

//     @Override
//     public void changeColor(String color) {
//         this.color = color;
//         System.out.println("Color changed to: " + color);
//     }
// }
// public class Revision {
//     public static void main(String[] args) {
//         SmartLamp lamp = new SmartLamp();

//         lamp.turnOn();
//         lamp.increaseLevel();
//         lamp.increaseLevel();
//         lamp.changeColor("Blue");
//         lamp.turnOff();
//     }
// }
 
//  @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ MULTIPLE TRY CATCH EXCEPTION@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// public class Revision {
// public static void main(String[] args) {
//     try {
//         int[] num = new int[5];
//         num[5] = 40/0;
//     } catch (ArithmeticException e) {
//         System.out.println("Artheimetic exceptionn occured "+ e.getMessage());
//     }
//     catch(ArrayIndexOutOfBoundsException e){
//         System.out.println("Array index out of bound "+ e.getMessage());
//     }catch(NumberFormatException e){
//         System.out.println("Number format exception "+e.getMessage());
//     }
// }
// // }

// try{
//     System.out.println("nested try block");
//     try {
//         int[]number = new int[5];
//         number[5]= 30/0;
//         try {
//             System.out.println("Number Format Exception");
//         } catch (NumberFormatException e) {
//             System.out.println(e.getMessage());
//         }
//     } catch (ArrayIndexOutOfBoundsException e) {
//         System.out.println("Arthimetic exceptionn occur"+e.getMessage());
//     }
// } catch(ArithmeticException e) {
//     System.out.println(e.getMessage());
// }
// }
// }
// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// class InvalidAgeException extends Exception{
//     public InvalidAgeException(String m){
//         super(m);
//     }
   
// }
// public class Revision{
// public static void validate(int age)
//     throws InvalidAgeException{
//         if(age<18){
//             throw new InvalidAgeException("Age must be 18 or above");

//         }
//         System.out.println("Valid age:"+age);;
//     }
//     public static void main(String[] args) {
//         try{
//             validate(19);
//             validate(13);
//         } catch(InvalidAgeException e ){
//             System.out.println("Caught exception:"+e.getMessage());
//         }
//     }
// } 


// password validator question@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@important imortant important 

// class EvenThread extends Thread{
//     public void run(){
//         for( int i=2; i<=10; i+=2){
//             System.out.println("Even Thread:"+ i);
//             try {
//                 Thread.sleep(100);
//             } catch (InterruptedException e) {
//                System.out.println(e);
//                 Thread.currentThread().interrupt();
//             }
//         }

//     }
// }

// class OddThread extends Thread{
//     public void run(){
//         for(int  i=1; i<10; i+=2){
//             System.out.println("Odd Thread:"+i+Thread.currentThread().getName()+"with priority"+Thread.currentThread().getPriority());
//             try {
//                 Thread.sleep(100);
//             } catch (InterruptedException e) {
//             System.out.println(e);
//             }

//         }
//     }
// }
// public class Revision{
//     public static void main(String[] args) {
//         EvenThread e1 = new EvenThread();
//         OddThread o1 = new OddThread();
//         e1.setPriority(Thread.MIN_PRIORITY);
//         o1.setPriority(Thread.MAX_PRIORITY);

//         e1.start();
//         o1.start();          //setPriority(int newPriority): This method is used to sets the priority of a thread.
//                              // getPriority(): This method is used to returns the current priority of the thread.
//     }
// }

// @@@@@@@@@@@@@@@@@@@@@@@@@2constructor overloading@@@@@@@@@@@@@@@@@@@@@@
// import java.util.Scanner;
// class Person{
//     String name;
//     int age;

//     Person(){
//         this.name = "un";
//         this.age = 0;
//     }
//     Person(String name){
//         this.name = name;
//         this.age = 0;
//     }
//     Person(String name, int age){
//         this.name = name;
//         this.age= age;
//     }public void display() {
//         System.out.printf("Name  and age of the constructor overloading:", name,age);
//     }
// }
//     public class Revision{
//         public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         // try {
//             // Using default constructor
//             Person n1 = new Person();
//             System.out.println("Default Constructor:");
//             n1.display();

//             // Using one-parameter constructor
//             System.out.print("\nEntername : ");
//             String name = sc.next();
//             Person n2 = new Person(name);
//             System.out.println("One-Parameter Constructor:");
//             n2.display();

            
//             System.out.print("\nEnter name and age ");
//             String name2 = sc.next();
//             int age = sc.nextInt();
//             Person p3 = new Person(name2, age);
//             System.out.println("Two-Parameter Constructor:");
//             p3.display();
//         }
//     }


// @@@@@@@@@@@@@@@@@@@@Super @@@@@@@@@@@@@@@
// public class Revision{
//     public static void main(String[] args) {
//         Dog d = new Dog();
//         d.display();
//         System.out.println("hello world");
//     }
// }
// class Animal{
//     int a = 20;
//     Animal(String type){
//         System.out.println("Animal constructor:"+type);
//     }
//     void display(){
//         System.out.println("I am a parent class");
//     }
// }


// class Dog extends Animal{
//     int a = 10;
//     Dog(){
//         super("Mammal");
//         System.out.println("Dog constructor");
//     }
//     void display(){
//         super.display();
//         System.out.println("Ia ma a child class"+super.a);

//     }
// }
// @@@@@@@@@@@@@@@@@@@@@@@@@break and continue staement in java@@@@@@@@@@@@@@@@@@@@

// public class Revision{
//     public static void main(String[] args) {
//         for (int i = 0; i < 10; i++) {
//             if(i ==5){
//                 System.out.println("Break the loop at i ==5");
//                 break;
//             }

//             System.out.println("Current value of i :"+ i);  
//             }
//             for (int i = 0; i < 10; i++) {
//             if (i == 2)
//                 continue;
//             // System.out.println("Continue the loop:");
//             System.out.print(i + " ");
//             // System.out.println("Loop finished. ");
            
//             }
//     }
// }

// @@@@@@@@@@@@@@@@@@@@@@2important @@@@@@@@@@@@@@@@@@@@
// import java.io.FileInputStream;
// import java.io.FileOutputStream;
// import java.io.IOException;

// public class FileCopy {
//     public static void main(String[] args) {
//         // Example file paths (change these to your actual file paths)
//         String sourcePath = "myfile.txt";
//         String destinationPath = "destination.txt";

//         File sourceFile = new File(sourcePath);
//         if(!sourceFile.exists()|| !sourceFile.isFile() ){
//         System.out.println("Source file does not exist or ia not a valid fiel:"+ sourcePath);
//         return;
//         }

//         // Use try-with-resources to ensure streams are closed automatically
//         try (FileInputStream fis = new FileInputStream(sourcePath);
//              FileOutputStream fos = new FileOutputStream(destinationPath)) {

//             byte[] buffer = new byte[1024]; // Buffer for reading chunks
//             int bytesRead;

//             // Read from source and write to destination
//             while ((bytesRead = fis.read(buffer)) != -1) {
//                 fos.write(buffer, 0, bytesRead);
//             }

//             System.out.println("File copied successfully from " + sourcePath + " to " + destinationPath);

//         } catch (IOException e) {
//             System.err.println("Error occurred while copying file: " + e.getMessage());
//         }
//     }
// }
// @@@@@@@@@@@@@static method@@@@@@@@@@@@@@@@@@@@@@@

// class Calculator{
//     static int add(int a , int b){
//         return a+b;
//     }
//     void instanceMethod(){
//         System.out.println("This is a instance method");
//     }
// }
// public class Revision{
//     public static void main(String[] args) {
//         int sum = Calculator.add(5,3);
//         System.out.println("Sum:"+sum);
//     }
// }
