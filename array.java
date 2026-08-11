//      static int sum()
     //{
    //     int sum = 0;
    //     int i;

    //     for(i = 0; i< arr.length; i++);
    //     sum += arr[i];
        
    //     return sum;
    // } 
  



    //  public static void main(String[] args) {
    //     int[] nums ={1,2,3,4,5};
    //     int sum = Arrays.stream(nums).sum();
    //      System.out.println(sum);
// }
// }
/////@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
// public class array {
//     public static int getMin(int[] arr) {
//         int res = arr[0];
//         for (int i = 1; i < arr.length; i++)
//             res = Math.min(res, arr[i]);
//         return res;
//     }

//     public static int getMax(int[] arr) {
//         int res = arr[0];
//         for (int i = 1; i < arr.length; i++)
//             res = Math.max(res, arr[i]);
//         return res;
//     }

//     public static void main(String[] args) {
//         int[] arr = {0, 500, 6, 46, 34, 23, 13, 53, 4};
//         System.out.println("Minimum element of array: " + getMin(arr));
//         System.out.println("Maximum element of array: " + getMax(arr));
//     }
// }

//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@


// public class array{
//     public static void main(String[] args) {
//         int[]arr = {-4,-2,5,6};
//         int max =  arr[0];                            // int max =  Integar.MAX_VALUE;
//         for (int i = 0; i < arr.length; i++) {
//             if(arr[i]>max) max =  arr[i];
//         }
//         System.out.println(max);
//     }
// }

//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@  SWAP  bubble sort

// public class array{
//     public static void print(int[] arr) {
//         for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();
//     }
//     public static void swap(int[] arr, int i,int j) {
//         int  temp = arr[i];
//         arr[i]=arr[j];
//         arr[j]= temp;
        
//     }
//     public static void main(String[] args) {
        
    
//         int[]arr = {-4,-2,5,6,7,5,89,24,57};
//         int n =  arr.length;
//         print(arr);

//         int i =0, j =n-1;
//         while(i<j){
//             swap(arr,i,j);
//             i++;
//             j--;
//         }
//         print(arr);
//     }
// }
//#################################################################     tuf         ####################################

// public class array {
//     static void bubble_sort(int[] arr, int n) {
//         for (int i = n - 1; i >= 0; i--) {
//             for (int j = 0; j <= i - 1; j++) {
//                 if (arr[j] > arr[j + 1]) {
//                     int temp = arr[j];
//                     arr[j] = arr[j + 1];
//                     arr[j + 1] = temp;
//                 }
//             }
//         }

//         System.out.println("After bubble sort: ");
//         for (int i = 0; i < n; i++) {
//             System.out.print(arr[i] + " ");
//         }
//         System.out.println();
//     }
//     public static void main(String args[]) {
//         int arr[] = {13, 46, 24, 52, 20, 9};
//         int n = arr.length;
//         System.out.println("Before Using Bubble Sort: ");
//         for (int i = 0; i < n; i++) {
//             System.out.print(arr[i] + " ");
//         }
//         System.out.println();
//         bubble_sort(arr, n);
//     }

// }
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
public class array {
    static void selection_sort(int arr[], int n) {
        for (int i = 0; i < n - 1; i++) {
            int mini = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[mini]) {
                    mini = j;
                }
            }
            //swap
            int temp = arr[mini];
            arr[mini] = arr[i];
            arr[i] = temp;
        }

        System.out.println("After selection sort:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]) {

        int arr[] = {13, 46, 24, 52, 20, 9};
        int n = arr.length;
        System.out.println("Before selection sort:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        selection_sort(arr, n);
    }
}
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////



//@@@@@@@@@@@@@@@@@@@@@  


// Java program for implementation of Selection Sort

// class array{

//     static void selectionSort(int[] arr){
//         int n = arr.length;
//         for (int i = 0; i < n - 1; i++) {
          
//             // Assume the current position holds
//             // the minimum element
//             int min_idx = i;

//             // Iterate through the unsorted portion
//             // to find the actual minimum
//             for (int j = i + 1; j < n; j++) {
//                 if (arr[j] < arr[min_idx]) {
                  
//                     // Update min_idx if a smaller element
//                     // is found
//                     min_idx = j;
//                 }
//             }

//             // Move minimum element to its
//             // correct position
//             int temp = arr[i];
//             arr[i] = arr[min_idx];
//             arr[min_idx] = temp;           
//         }
//     }

//     static void printArray(int[] arr){
//         for (int val : arr) {
//             System.out.print(val + " ");
//         }
//         System.out.println();
//     }
  
//     public static void main(String[] args){
//         int[] arr = { 64, 25, 12, 22, 11 };

//         System.out.print("Original array: ");
//         printArray(arr);

//         selectionSort(arr);

//         System.out.print("Sorted array: ");
//         printArray(arr);
//     }
// }


// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@Java program for implementation of Insertion Sort@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@2
// public class array{
//     /* Function to sort array using insertion sort */
//     void sort(int arr[])
//     {
//         int n = arr.length;
//         for (int i = 1; i < n; ++i) {
//             int key = arr[i];
//             int j = i - 1;

//             /* Move elements of arr[0..i-1], that are
//                greater than key, to one position ahead
//                of their current position */
//             while (j >= 0 && arr[j] > key) {
//                 arr[j + 1] = arr[j];
//                 j = j - 1;
//             }
//             arr[j + 1] = key;
//         }
//     }

//     /* A utility function to print array of size n */
//     static void printArray(int arr[])
//     {
//         int n = arr.length;
//         for (int i = 0; i < n; ++i)
//             System.out.print(arr[i] + " ");

//         System.out.println();
//     }

//     // Driver method
//     public static void main(String args[])
//     {
//         int arr[] = { 12, 11, 13, 5, 6 };

//         array ob = new array();
//         ob.sort(arr);

//         printArray(arr);
//     }
// }




//public class array {
    //public static void main(String[] args) {
//         int[] numbers = {10, 20, 30, 40, 50};
//         int sum = 0;

//         for (int num : numbers) {
//             sum += num;
//         }

//         double average = (double) sum / numbers.length;
//         System.out.println("Average: " + average);
//     }
// }


//@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ Eqiibrium element  time complexitiy is 0(n2)@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@222
// public class array {
//     public static int findEquilibriumIndex(int[] arr) {
//         int totalSum = 0, leftSum = 0;

//         // Calculate the total sum of the array
//         for (int num : arr) {
//             totalSum += num;
//         }

//         // Iterate through the array to find the equilibrium index
//         for (int i = 0; i < arr.length; i++) {
//             totalSum -= arr[i]; // Subtract the current element from totalSum to get the right sum

//             if (leftSum == totalSum) { // Check if left sum equals right sum
//                 return i;
//             }

//             leftSum += arr[i]; // Add the current element to the left sum
//         }

//         return -1; // Return -1 if no equilibrium index is found
//     }

//     public static void main(String[] args) {
//         int[] arr = {1, 3, 5, 2, 2};
//         int index = findEquilibriumIndex(arr);

//         if (index != -1) {
//             System.out.println("Equilibrium index found at: " + index);
//         } else {
//             System.out.println("No equilibrium index found.");
//         }
//     }
// }
