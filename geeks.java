// public class geeks{
    // Java code to Segregate 0s and 1s in an array
// public class geeks {
    
//     // function to segregate 0s and 1s
//     static void segregate0and1(int arr[], int n)
//     {
//         int count = 0; // counts the no of zeros in arr
    
//         for (int i = 0; i < n; i++) {
//             if (arr[i] == 0)
//                 count++;
//         }

//         // loop fills the arr with 0 until count
//         for (int i = 0; i < count; i++)
//             arr[i] = 0;

//         // loop fills remaining arr space with 1
//         for (int i = count; i < n; i++)
//             arr[i] = 1;
//     }
    
//     // function to print segregated array
//     static void print(int arr[], int n)
//     {
//         System.out.print("Array after segregation is ");
//         for (int i = 0; i < n; i++)
//             System.out.print(arr[i] + " ");    
//     }
    
//     // driver function
//     public static void main(String[] args)
//     {
//         int arr[] = new int[]{ 0, 1, 0, 1, 1, 1 };
//         int n = arr.length;

//         segregate0and1(arr, n);
//         print(arr, n);
        
//     }
// }

//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// import java.util.Arrays;

// public class geeks {
//     public static void segregate0and1(int[] arr) {
//         int lo = 0;
//         int hi = arr.length - 1;

//         while (lo < hi) {
//             if (arr[lo] == 1) {
//                 if (arr[hi] != 1) {
//                     int temp = arr[lo];
//                     arr[lo] = arr[hi];
//                     arr[hi] = temp;
//                     lo++;
//                     hi--;
//                 } else {
//                     hi--;
//                 }
//             } else {
//                 lo++;
//             }
//         }
//     }

//     public static void main(String[] args) {
//         int[] arr = {0, 1, 0, 1, 1, 1};

//         segregate0and1(arr);

//         System.out.print("Array after segregation is ");
//         System.out.println(Arrays.toString(arr));
//     }
// }
//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// sav= SavAcct("Alice", "SA123")
// sav.deposit(1000)
// sav.compute_interest()
// sav.withdraw(200)
// sav.display_balance()

// print()
// curr = currAcct("Bob", "CA456")
// curr.deposit(1000)
// curr.withdraw(600)
// curr.display_balance()


// class Account:
//     protected String customerName;
//     protected String accountNumber;
//     protected String accountType;
//     protected double balance;

//     public Account(String customerName,  String accountNumber, String accountType, double initialBalance){
//         this.customerName= customerName;
//         this.accountNumber=accountNumber;
//         this.accountType = accountType;
//         this.balance = initialBalance;
//     }

//     public void
//     displayBalance() {
//         System.out.println("Current balance: " + balance);
//     }
// }

// class Account {
//     protected String customerName;
//     protected String accountNumber;
//     protected String accountType;
//     protected double balance;

//     public Account(String customerName, String accountNumber, String accountType, double initialBalance) {
//         this.customerName = customerName;
//         this.accountNumber = accountNumber;
//         this.accountType = accountType;
//         this.balance = initialBalance;
//     }

//     public void deposit(double amount) {
//         if (amount > 0) {
//             balance += amount;
//             System.out.println("Deposited: " + amount);
//         } else {
//             System.out.println("Invalid deposit amount");
//         }
//     }

//     public void withdraw(double amount) {
//         if (amount > 0 && amount <= balance) {
//             balance -= amount;
//             System.out.println("Withdrawn: " + amount);
//         } else {
//             System.out.println("Invalid withdrawal amount or insufficient balance");
//         }
//     }

//     public void displayBalance() {
//         System.out.println("Current balance: " + balance);
//     }
// }

// class SavAcct extends Account {
//     private double interestRate;

//     public SavAcct(String customerName, String accountNumber) {
//         super(customerName, accountNumber, "Savings", 0.0);
//         this.interestRate = 0.04; // 4% interest rate
//     }

//     public void computeInterest() {
//         double interest = balance * interestRate;
//         deposit(interest);
//         System.out.println("Interest computed: " + interest);
//     }
// }

// class CurrAcct extends Account {
//     private double overdraftLimit;      
//     public CurrAcct(String customerName, String accountNumber) {
//         super(customerName, accountNumber, "Current", 0.0);
//         this.overdraftLimit = 500.0; // Overdraft limit
//     }

//     //@Override
//     public void withdraw(double amount) {
//         if (amount > 0 && amount <= balance + overdraftLimit) {
//             balance -= amount;
//             System.out.println("Withdrawn: " + amount);
//         } else {
//             System.out.println("Invalid withdrawal amount or overdraft limit exceeded");
//         }
//     }
// }

// import java.util.Scanner;

// abstract class Shape {
//     abstract void area();
// }

// class Circle extends Shape {
//     double radius;

//     Circle(double radius) {
//         this.radius = radius;
//     }

//     // @Override
//     void area() {
//         double result = Math.PI * radius * radius;
//         System.out.println("Area of Circle: " + result);
//     }
// }

// class Rectangle extends Shape {
//     double length, width;

//     Rectangle(double length, double width) {
//         this.length = length;
//         this.width = width;
//     }

//     // @Override
//     void area() {
//         double result = length * width;
//         System.out.println("Area of Rectangle: " + result);
//     }
// }

// class Triangle extends Shape {
//     double base, height;

//     Triangle(double base, double height) {
//         this.base = base;
//         this.height = height;
//     }

//     // @Override
//     void area() {
//         double result = 0.5 * base * height;
//         System.out.println("Area of Triangle: " + result);
//     }
// }

// public class inheritance {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         // Circle
//         System.out.print("Enter radius of circle: ");
//         double r = sc.nextDouble();
//         Shape circle = new Circle(r);
//         circle.area();

//         // Rectangle
//         System.out.print("Enter length and width of rectangle: ");
//         double l = sc.nextDouble();
//         double w = sc.nextDouble();
//         Shape rectangle = new Rectangle(l, w);
//         rectangle.area();

//         // Triangle
//         System.out.print("Enter base and height of triangle: ");
//         double b = sc.nextDouble();
//         double h = sc.nextDouble();
//         Shape triangle = new Triangle(b, h);
//         triangle.area();

//         sc.close();
//     }
// }


// @@@@@@@@@@@@@@@@@@@@@

// public class geeks {
//     public static long maxSubarraySum(int[] arr, int n) {
//         long maxi = Long.MIN_VALUE; // maximum sum
//         long sum = 0;

//         for (int i = 0; i < n; i++) {

//             sum += arr[i];

//             if (sum > maxi) {
//                 maxi = sum;
//             }

//             // If sum < 0: discard the sum calculated
//             if (sum < 0) {
//                 sum = 0;
//             }
//         }

//         // To consider the sum of the empty subarray
//         // uncomment the following check:

//         //if (maxi < 0) maxi = 0;

//         return maxi;
//     }

//     public static void main(String args[]) {
//         int[] arr = { -2, 1, -3, -5, 4};
//         int n = arr.length;
//         long maxSum = maxSubarraySum(arr, n);
//         System.out.println("The maximum subarray sum is: " + maxSum);

//     }

// }



// @@@@@@@@@@@@@@@@@
// class Solution {
//     public int maxSubArray(int[] nums) {
//         int maxsum= Integer.MIN_VALUE;
//         int n = nums.length;
//         int sum =  0;
//         if(n==1)
//         return nums[0];
//         for(int i =1; i<n; i++){
//             sum+=nums[i];
        
//             if(sum>maxsum){
//                  maxsum= sum;
//             }
//             if(sum<0) {
//                 sum=0;
//             }
//         }   
        
//     return maxsum;
//     }

//  public static void main(String args[]) {
//         int[] nums = { 5,4,-1,7,8};
//          int n = nums.length;
//         int maxSum = maxSubArray(int nums, int n );
//         System.out.println("The maximum subarray sum is: " + maxSum);

//     }

// }

// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

class geeks{

    
//     int fact(int n)
//     {
//         int result;

//         if (n == 0)  //we can also write n===1 
//             return 1;
//         result = fact(n - 1) * n;
//         return result;
//     }
// }


// class Recursion {

    
//     public static void main(String[] args)
//     {
//         geeks f = new geeks();

//         System.out.println("Factorial of 3 is "+ f.fact(3));
//     }
// }
//  @@@@@@@@@@@power of some value@@@@@@@@@@@@@
// public static double power(double n, int p ){
//    if(p==0){
//     return 1;
// }else if (p>0){
//     return n*power(n, p-1);
// }else{
//     return 1/ power(n, -p);
// }
// }
// public static void main(String[] args) {
//     double n = 2;
//     int p = 3;
//     System.out.println("Power is"+power(n, p));
// }
// }

// @@@@@@@@sum of array by using recrusion@@@@@@@@@@@@@@@@@@@2
public static int sum(int[]arr, int n ){
    if(n ==arr.length){
        return 0;
    }return arr[n]+sum(arr, n+1);
}
public static void main(String[] args) {
    int[]arr={1,3,6,9,4,2};
    System.out.println("Sum of the given array is :"+ sum(arr, 1));
}
}

// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@


// import java.util.Scanner;

// public class test {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Hello! How are you");
//         System.out.print("Press enter key..");
//         String enter = sc.nextLine();

//         System.out.println("I am good");
//         sc.close();

// }
// }
