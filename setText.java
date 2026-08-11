// class A
// {
//     A()
//     {
//         System.out.println("class A constructor");
//     }
// }
// class B extends A
// {
//     B()
//     {
//         System.out.println("class B constructor");
//     }
// }
// class C extends B
// {
//     C()
//     {
//         System.out.println("class C constructor");
//     }
// }
// public class constructorchaning {
//     public static void main(String[] args) {
//         C ob= new C();   
//     }
 
// }

// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@super

// class A{
//     public A (int i) {
//         System.out.println("the valve of A" + i);

//     }
// }
// class B extends A{
//     public B(int i) {
//         super(i);
//         System.out.println("the valve of B" + i);
        
//     }
// }
// class C extends B{
//     public C (int i) {
//         super(i);
//         System.out.println("the valve of C" + i);
        
//     }
// }

// public class constructor{
//     public static void main(String[] args) {
//         C c1 = new C(5);
//     }
// }



// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@while


// public class constructor{
//     public static void main(String[] args) {
//         System.out.println("Array printed using for loop");
//         arr ={1,2,3,4,5};
//         for(int i=0 ; i<arr.length(); i++){
//             System.out.println(arr[i] +  " ");

//         }
//     int i = 0;
//     while(i<arr.length()){
//         System.out.println(arr[i] + " ");
//         i++;
//     }
//     System.out.println("\n\nArray printed using for each loop");

//     for(int e : arr){
//         System.out.println(e + " ");
//     }
//     }

// }
// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@/
// A Class that represents user-defined exception
// class MyException extends Exception {
//     public MyException(String m) {
//         super(m);
//     }
// }

// // A Class that uses the above MyException
// public class setText {
//     public static void main(String args[]) {
//         try {
            
//             // Throw an object of user-defined exception
//             throw new MyException("This is a custom exception");  
//         }
//         catch (MyException ex) {
//             System.out.println("Caught");  
//             System.out.println(ex.getMessage());  
//         }
//     }
// }
// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@//

// class InvalidAgeException extends Exception{
//     public InvalidAgeException(String m){
//         super(m);
//     }
   
// }

// public class setText{
//     public static void validate(int age)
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
// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
class DivideByZeroException extends RuntimeException{
    public DivideByZeroException(String m){
        super(m);
    }
}
public class setText{
    public static void divide(int a, int b)  throws DivideByZeroException{
        if (b==0){
            throw new DivideByZeroException("Division by zero is not alllowed.");
        }
        System.out.println("Result:"+(a/b));
    }
    public static void main(String[] args) {
        try {
            divide(10,0);
        } catch (DivideByZeroException e) {
            System.out.println("Caught Exception:"+ e.getMessage());
        }
    }
}

