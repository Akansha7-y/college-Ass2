
// import java.util.ArrayList;
// public class inheritance{
//     public static void main(String[] args) {
//         library lb =new library();
//         Book b1 = new Book("untold story","Akansha","1111");
//         Book b2 = new Book("Cyber Encounters" , "Ashok Kumar and OP Manocha","1234");
//         Book b3 = new Book("Four Stars of Destiny","General Manoj Mukund Naravane","567");
//         lb.addBook(b1);
//         lb.addBook(b2);
//         lb.addBook(b3);
//         lb.displayAllBook();

//     }
// }
// class Book {
//     private String title;
//     private String author;
//     private String isbn;

//     Book(String title, String author, String isbn){
//         this.title=title;
//         this.author=author;
//         this.isbn=isbn;
//     }
//     public String gettitle(){
//         return title;
//     }
//     public String getauthor(){
//         return author;
//     }
//     public String getisbn(){
//         return isbn;
//     }
//     public void display(){
//         System.out.println("Title:"+title);
//         System.out.println("Author:"+author);
//         System.out.println("ISBN:"+isbn);
//     }
// }
// class library{
//     ArrayList<Book>b;
//     library(){
//         b = new ArrayList<>();
//     }
//     public void  addBook(Book bg){
//         b.add(bg);
//         System.out.println(bg.gettitle()+". successfully added.");
      
//     }
//     public void removeBook(String isbn){
//         for(Book a:b){
//             if(a.getisbn().equals(isbn)){
//                 b.remove(a);
//                 System.out.println("Successfully removed.");
//                 return;
//             }
//         }
//         System.out.println("Book not found with isbn"+isbn);
//     }
//     public void displayAllBook(){
//         if(b.isEmpty()){
//             System.out.println("No book in the library");
//             return;
//         }
//         System.out.println("Books in the library:");
//         for(Book a:b){
//             a.display();
//         }
//     }

// }

// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// public class inheritance {

//     // Main driver method
//     public static void main(String[] args)
//     {

//         // Declaring and initializing custom integer array
//         int arr[] = { 1, 2, 3 };

//         // final with for-each statement legal statement
//         for (final int i : arr)
//             System.out.print(i + " ");
//     }
// }



// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// public class inheritance {
//     public static void main(String[] args) {
//         final int VALUE = 10; // declaring a final variable
        
//         System.out.println("The value is: " + VALUE);
        
//         final String MESSAGE = "Hello, world!"; // declaring a final variable
//         System.out.println(MESSAGE);
        
//         MyClass myObj = new MyClass();
//         myObj.printMessage();
//         myObj.printFinalMessage();
        
//     }
// }

// class MyClass {
//     final String message = "Hello!"; // declaring a final instance variable
    
//     void printMessage() {
//         System.out.println(message);
//     }
    
//     void printFinalMessage() {
//         final String finalMessage = "Hello, final!";
//         System.out.println(finalMessage);
//     }
// }

// final class MyOtherClass { // declaring a final class
     
// }

// !!!!!!!!!!!!@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

//  class MathConstants{
//     public static final double PI= 3.1415;
//     public static final double E = 2.71;
        
//     }
// class Shape {
//     public final void calculateArea(){
//         System.out.println("General Shape - area can not bedirected");
//     }
// }

// class Circle extends Shape{
//     private final double radius;
//     public Circle(double radius){
//         this.radius = radius;
//     }

//     public double getArea(){
//         return MathConstants.PI*radius*radius;
//     }

//     public void tryReassignRadius(){

//     }
// }

//   public class Finalkeyword {
//     public static void main(String[] args) {
//         System.out.println("PI:"+ MathConstants.PI);
//         System.err.println("E:"+ MathConstants.E);
//         Circle c1 = new Circle(7);

//         System.out.println("Circle radius: "+ 7);
//         System.out.println("Circle Area:"+ c1.getArea());
//         c1.calculateArea();
//     }
// }

// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@