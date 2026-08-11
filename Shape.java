

//   class Shape{
//     int rectangle;
//     int square;
//     int circle;

  
//   Shape( int rectangle,int square,int circle){
//     this.rectangle = rectangle;
//     this.square = square;
//     this.circle = circle;
//   }
// }
// public class main{
//     public static void main(String[] args) {
//     Shape s1= new shape("rectangle",10);
//     Shape s2= new shape("square:",5);
//     Shape s3 = new shape("circle:",7);

//     System.out.println(s1.rectangle);  
//         System.out.println(s2.square);  
//     }
// }


// class Shape{
//    static void m1(){
//     System.out.println("from m1");
//   }
//   public static void main(String[] args) {
//     m1();
//   }
// }


// class Shape{
//   static int a = 10;
//   static int b;
//   int c = 5;
//   static {
//         System.out.println("Static block initialized.");
//         b = a * 4;
//     }

//     public static void main(String[] args)
//     {
//       Shape ac = new Shape();
//       Shape bc = new Shape();
//       Shape cc = new Shape();

//       ac.a++;
//       bc.a++;
//       ac.c++;
//       bc.c++;
//        System.out.println("from main");
//        System.out.println("Value of a : "+ac.c);//ans = 6
//        System.out.println("Value of b : "+cc.c);// ans = 5
//     }
// }




//default and parametrized  constructor
// class Shape{


//   int a, b ;
//     // Default Constructor
//     Shape() { 
//         System.out.println("Default constructor"); 
        
//     }
//     Shape(int a, int b ){
//       this.a = a;
//       this.b =b;
//     }

//     Shape(Shape obj2){
//       this.a =obj2.a ;
//       this.b = obj2.b;
//     }

//     // Driver function
//     public static void main(String[] args)
//     {
        
//         Shape hello = new Shape();
//         System.out.println("Parametrized constructor:");
//         Shape s1 = new Shape(1,6);
//         System.out.println("shape:"+s1.a+"and"+s1.b);
//         System.out.println("copy constructor:");
//         Shape s2 = new Shape(2,5);
//         System.out.println("shape2: "+s2.a+" and "+s2.b);

    
//     }
// }


// Java program to demonstrate accessing
// a static nested class

// // outer class
// class OuterClass {
//     // static member
//     static int outer_x = 10;

//     // instance(non-static) member
//     int outer_y = 20;

//     // private member
//     private static int outer_private = 30;

//     // static nested class
//     static class StaticNestedClass {
//         void display()
//         {
            
//             System.out.println("outer_x = " + outer_x);

            
//             System.out.println("outer_private = "
//                                + outer_private);

//             // The following statement will give compilation
//             // error as static nested class cannot directly
//             // access non-static members
//             // System.out.println("outer_y = " + outer_y);
          
//               // Therefore create object of the outer class 
//               // to access the non-static member
//               OuterClass out = new OuterClass();
//               System.out.println("outer_y = " + out.outer_y);
          
          
//         }
//     }
// }

// // Driver class
// public class Shape {
//     public static void main(String[] args)
//     {
//         OuterClass.StaticNestedClass nestedObject
//             = new OuterClass.StaticNestedClass();

//         nestedObject.display();
//     }
// }

// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
// import java.util.ArrayList;

// public class UnionIntersection {
//     public static void main(String[] args) {
//         int[] arr1 = {1, 2, 4, 5, 6};
//         int[] arr2 = {2, 3, 5, 7};

//         System.out.println("Union: " + findUnion(arr1, arr2));
//         System.out.println("Intersection: " + findIntersection(arr1, arr2));
//     }
// // Union: set of unique element from both array. 

// // Traverse both arrays simultaneously.Add the smaller element to the result and move the pointer.
// // If elements are equal, add one of them and move both pointers.Add remaining elements from either array.
//     public static ArrayList<Integer> findUnion(int[] arr1, int[] arr2) {
//         ArrayList<Integer> union = new ArrayList<>();
//         int i = 0, j = 0;

//         while (i < arr1.length && j < arr2.length) {
//             if (arr1[i] < arr2[j]) {
//                 union.add(arr1[i++]);
//             } else if (arr1[i] > arr2[j]) {
//                 union.add(arr2[j++]);
//             } else {
//                 union.add(arr1[i]);
//                 i++;
//                 j++;
//             }
//         }

//         // Add remaining elements
//         while (i < arr1.length) union.add(arr1[i++]);
//         while (j < arr2.length) union.add(arr2[j++]);

//         return union;
//     }
// //intersection Traverse both arrays simultaneously.Add the element to the result only if it is present in both arrays. Move pointers accordingly         
//     public static ArrayList<Integer> findIntersection(int[] arr1, int[] arr2) {
//         ArrayList<Integer> intersection = new ArrayList<>();
//         int i = 0, j = 0;

//         while (i < arr1.length && j < arr2.length) {
//             if (arr1[i] < arr2[j]) {
//                 i++;
//             } else if (arr1[i] > arr2[j]) {
//                 j++;
//             } else {
//                 intersection.add(arr1[i]);
//                 i++;
//                 j++;
//             }
//         }

//         return intersection;
//     }
// }

// @@@@@@@@@@@@@@@@@@@@@@@#######################################%%%%%%%%%%%%%%%%%%%%%%%%%%$$$$$$$$$$$$$$$$$$$$$$$$











    
