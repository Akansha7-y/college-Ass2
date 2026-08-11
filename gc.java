//import java.util.Scanner;

// public class Practice {
//     public static void main(String[] args) {
        // System.out.println("Hello Wolrd!");
          
        //Scanner sc = new Scanner(System.in);
        //  System.out.println("Enter your number");
        //  int num_1= sc.nextInt();

        //  System.out.println("Lucky number is:"+num_1);

        // System.out.println("Enter a character");
        // char ch = sc.next().charAt(0);
        // System.out.println("Character is"+ch);


        // int p = 10, q = 7;
        // System.out.println(p|q); // or  
        // System.out.println(p&q);  //and
        // System.out.println(p^q);  // not

        // System.out.println(p<<1);//left shift   a<<b= a*2^b
        // System.out.println(p<<2);

        // System.out.println(p>>1);//right shift   a>>b=a/2^b
        // System.out.println(q>>2);

        // Scanner sc = new Scanner(System.in);
        // int num = sc.nextInt();
        // String ans ;
        // ans=( num %2 ==0) ? "even":"odd";
        // System.out.println(ans);


        // int a = 1;
        // while (a< 4){
        // System.out.println(a+",");
        // a++;
        // }


//binary to decimal::::
        // int binary_num =  sc.nextInt();
        // int ans = 0;
        // int pw = 1; // pw = power of 2  2^0 =1
        // while(binary_num >0 ){
        //     int unit_digit = binary_num % 10;
        //     ans+= (unit_digit * pw);
        //     binary_num/= 10;
        //     pw+=2;

        // }
        // System.out.println(ans);




//decimal to binary::::        
        // int decimal_num = sc.nextInt();
        // int ans = 0;
        // int pw =1;

        // while (decimal_num>0){
        //     int parity = decimal_num%2;
        //     ans+=(parity*pw);
        //     pw*=10;
        //     decimal_num/=2;
        // }
        // System.out.println(ans);


// Reverse the number:::::
        // int n = sc.nextInt();
        // int ans =0;
        // while(n>0){
        //     ans =( ans*10 +n%10);
        //     n/=10;
        // }
        // System.out.println(ans);




// Array:::::
  

        // int[]ages = new int[5];
        
        // String[]name ={"Akansha","Neha","Dhruv"};

//         ages[0]= 19;
//         ages[1]= 17;
//         ages[2]= 14;

//         System.out.println(ages[0]);
//         System.out.println(ages[1]);
//         System.out.println(ages[3]);

//         System.out.println(name[0]);
//         System.out.println(name[1]);
//         System.out.println(name[2]);

//     }
//     }

// import java.util.ArrayList;

// public class Practice {
//     public static void main(String[] args) {
//         // Initialize a dynamic array
//         ArrayList<Integer> dynamicArray = new ArrayList<>();

//         // Adding elements
//         dynamicArray.add(1);
//         dynamicArray.add(2);
//         dynamicArray.add(3);
//         dynamicArray.add(4);
//         dynamicArray.add(5);

//         // Accessing elements
//         System.out.println("First Element: " + dynamicArray.get(0)); // Output: 1

//         // Removing an element
//         dynamicArray.remove(2); // Removes the element at index 2 (which is 3)

//         // Displaying the dynamic array
//         System.out.println("Dynamic Array: " + dynamicArray); // Output: [1, 2, 4, 5]

//         // Size of the dynamic array
//         System.out.println("Size of Dynamic Array: " + dynamicArray.size()); // Output: 4
//     }
// }

// class Practice{
    
//     static void reverseArray(int[] arr) {
//         int n = arr.length;
        
//         // Iterate over the first half 
//         // and for every index i, swap
//         // arr[i] with arr[n - i - 1]
//         for (int i = 0; i < n / 2; i++) {
//             int temp = arr[i];
          
//             arr[i] = arr[n-i-1];
//             arr[n-i-1] = temp;
        
//         }
//     }

//     public static void main(String[] args) {
//         int[] arr = { 1, 4, 3, 2, 6, 5 };

//         reverseArray(arr);
  
//         for (int j = 0; j < arr.length; j++) 
//             System.out.print(arr[j] + " ");
//     }
// }

// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// class gc{
//         protected void finalize(){
//                 System.out.println("Object is eligible for garbage collection");
//         }

//         public static void main(String[] args) {
//                 gc G = new gc();
//                 gc F = new gc();
//                 gc H = new gc();
//                 // gc A ;
//                 new gc();
//                 G = null;
//                 // F = null;
//                 F=H;
//                 F =null;
//                 H=null;
//                 System.gc();
//         }
// }
// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@


// class gc{
//         String name;
//         gc(String name){
//                 this.name=name;
//         }
//         protected void finalize(){
//                 System.out.println("Object"+name+"is garbage collection" );
//         }

//         public static void main(String[] args) {
//                 gc G = new gc("111111111");
//                 gc F = new gc("22222222222");
//                 gc H = new gc("333333333333");
               
//                 G = null;
//                 F = null;
//                 H = null;
//                 System.gc();
//                 System.out.println("main method");
//         }
// }

// @@@@@@@@@@@@@@@@@@@@@@@@#$$$$$$$$$$$$$$$$$$$$$$$$$$$

class Demo{
        private String name;
        Demo (String name){
                this.name = name;
        }
        protected void finalize(){
                System.out.println("final called for object"+ name);
        }
}

public class gc{
        public static void main(String[] args) {
                Demo[]arr =new Demo[3];
                arr[0]= new Demo("object 1");
                arr[0]= new Demo("object 2");
                arr[0]= new Demo("object 3");
                arr[1]= null;
                arr[2]= null;
                System.gc();
                System.out.println("Main method");
        }
}
