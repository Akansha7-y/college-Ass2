// import java.util.Scanner;

// public class classassign {
//    public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.print("Enter a character: ");
//     // char ch ;
//     char input = sc.next().charAt(0);
//     char ch = Character.toLowerCase(input);


//     if(ch>='a'&& ch<='z'){
//         if(ch =='a'|| ch =='e'|| ch=='i'|| ch=='o'|| ch =='u'){
//             System.out.println(ch+"is a vowel");
//         }else{
//             System.out.println("is consonant");
//         }
//     }   else if(ch>='0' && ch<='9'){
//             System.out.println(ch+"is a number");
//         }else{
//             System.out.println(ch+"is a special character.");
//         }
    
//     sc.close();
//     }
// }

// @@@@@@@@@@@@@@@@@@@@@@@@@@@@ bonus bonus bonus bonus @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// import java.util.Scanner;

// public class classassign{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the salary of employee");
//         double salary = sc.nextDouble();
//         System.out.println("Enter the year of services:");
//         int yearOfService = sc.nextInt();

//         double bonus = 0;
//         if(yearOfService>=10){
//             bonus = salary*0.10;
//         }else if (yearOfService>=5 && yearOfService<=9) {
//             bonus =  salary*0.05;
            
//         }else{
//             bonus = salary*0.02;
//         }

//         double netSalary = salary+bonus;
//         System.out.println("Net salary after bonus:"+netSalary);
//         sc.close();
//     }
// }

// @@@@@@@@@@@@@@@@@@ ARRRAY ARRAY ARRAY @@@@@@@@@@@@@@@@@@@@@@@@@

// import java.util.Scanner;

// public class classassign{
//     public static void main(String[] args) {
//        Scanner sc =  new Scanner(System.in);
//        System.out.print("Enter the size of the array:");
//        int size = sc.nextInt();
//        int[]array = new int[size];
//        int count =0;
//        System.out.println("Enter the elements of the array:");
//        for(int i = 0; i<size; i++){
//         System.out.println("Element"+(i+1)+":");
//         array[i]= sc.nextInt();
//        }

//         int element = sc.nextInt();
//         for(int i:array){
//             if(i==element){
//                 count++;
//             }
        
//         if(count==0){
//             System.out.println("Element not found.");
//         }else if(count==1){
//             System.out.println("no duplicate found");
//         }else{
//             System.out.println("Duplicate number found");
//         }
//     }
//         sc.close();
//     }
    
// }

// @@@@@@@@@@@@@@@@@@@@@@@@@@ THROW   QUESTION @@@@@@@@@@@@@@@@@@@
// class  IllegalAccessException extends Exception{
//     public IllegalAccessExceptio(String m){
//         super(m);
//     }
// }
//////////////////////////
// public class  classassign{
//     public static  void fun() throws IllegalAccessException{
//         System.out.println("Inside fun().");
//         throw new IllegalAccessException("demo");

//     }
//     public static void main(String[] args) {
//         try {
//             fun();
//         } catch (IllegalAccessException e) {
//             System.out.println("Exception" + e.getMessage());
//         }
//     }
// }



// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// class classassign{
//     static void fun() throws IllegalAccessException, ArithmeticException{
//         System.out.println("Inside fun().");
//         int a=10, b=2;
//         int c=a/b;
//         throw new IllegalAccessException("demo");

//     }

//     public static void main(String[] args) {
//         try {
//             fun();
//         } catch (IllegalAccessException e) {
//             System.out.println("Caught in main."+e.getMessage());
//         }
//         catch(ArithmeticException p){// p is the variable which store the value of ArithematicException and throw the exception
//             System.out.println("Caught arithematic exception."+p);
//         }
        
//     }
// }
// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// public class classassign{
//     public static void main(String[] args) {
//         try {
//             divideByZero();
//         } catch (ApplicationException e) {
//             System.out.println("Caught:"+e.getMessage());
//             System.out.println("Cause:"+e.getCause());
//         }
//     }
//     public static void divideByZero() throws ApplicationException{
//         try {
//             int result=10/0;
//         } catch (ApplicationException e) {
//             throw new ApplicationException("Custom Exception:Division by zero"+ e);
//         }
//     }
// }
// class ApplicationException extends Exception{
//     public ApplicationException(String m){
//         super(m);
//     }
// }

