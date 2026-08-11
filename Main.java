
// having constructor, data member, and methods

// abstract class Subject {
// Subject() { 
//       System.out.println("Learning Subject"); 
//     }
  
//       abstract void syllabus();
//       final void display(){
//         System.out.println("I am a final method.");
//       }
//       void Learn(){
//           System.out.println("Preparing Right Now!");
//     }
//     static void study(){
//         System.out.println("I am a static method .");
//     }
// }

// class IT extends Subject {
//   void syllabus(){
//     System.out.println("C , Java , C++");
//   }
// }

// class GFG {
//     public static void main(String[] args) {
//         Subject x=new IT();
      
//           x.syllabus();
//           x.Learn();
//           x.display();
//           Subject.study();
//     }
// }



// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
// interface InterfaceName {
//     // Constant fields (public static final by default)  
//     int CONSTANT = 10;  
//     // Abstract method (public abstract by default)  
//     void methodName();  
//     // Default method (JDK 8+)  
//     default void defaultMethod() {  
//         System.out.println("Default implementation");  
//     }  
//     // Static method (JDK 8+)  
//     static void staticMethod() {  
//         System.out.println("Static method in interface");  
//     }  
//     // Private method (JDK 9+)  
//     private void privateMethod() {  
//         System.out.println("Private helper method");  
//     }  
// }


// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@###########################$$$$$$$$$$$$$$$$$$$%%%%%%%%%%%%%%%%%%%5

// interface Printable{
//     void print();

// }
// interface Showable{
//     void show();
// }
// public class Document implements  Printable, Showable{
//     public void print(){
//         System.out.println("implementation of print");
//     }
//     public void show(){
//         System.out.println("implemenation of show");
//     }
//     public static void main(String[] args) {
//         Document d = new Document();
//         d.show();
//         d.print();
//         System.out.println("Hello duniya : I don't need anyone");
//     }
// }


// @@@@@@@@@@@@@@@@@@@@@@@@@###############%%%%%%%%%$$$$$$$^^^^^^^^^^^^$############################&&&&&&&&&&&&&&&&&&&&&@@@@@@@@@

// interface PersonalDetails{
//     void getPersonalDetails();
// }
// interface WorkDetails{
//     void getWorkDetails();
// }

// class Employee implements PersonalDetails, WorkDetails{
//       private String name;
//       private int age;
//       private String address;
//       private String employeeID;
//       private String department;
//       private String role;


//       public Employee(String name, int age, String employeeID, String department, String role){
//         this.name=name;
//         this.age = age;
//         this.address = address;
//         this.department = department;
//         this.role= role;
//       }

//       @Override
//       public void getPersonalDetails(){
//         System.out.println("Personal details:");
//         System.out.println("Name:"+name);
//         System.out.println("age:"+age);
//         System.out.println("address:"+ address);
//       }
//       @Override
//        public void getWorkDetails(){
//         System.out.println("Work Details:");
//         System.out.println("Employee:"+employeeID);
//         System.out.println("Department:"+department);
//         System.out.println("Role:"+role);
//        }
// }

// public class Main{
//   public static void main(String[] args) {
//     Employee employee= new Employee("Akansha", 16, "A111", "CSE", "Software developer");{

//     employee.getPersonalDetails();
//     System.out.println();
//     employee.getWorkDetails();
//     }
//   }
// }

// @@@@@@@@@@@@@@@@@@@@@@@@@@@$$$$$$$$$$$$$$$$$$$$$$$^^^^^^^^^^^$$$$$$$$$$$$$$$$$$$$$$&&&&&!!!!!!!!!!!!!!!!!!

// 