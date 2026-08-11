public class binarysearch {
   static int binarySearch(int a[], int s, int e, int x)
    {
        while (s <= e) {
            int m = (s + e) / 2;

            
            if (a[m] == x) {
                return m;
 // If element is smaller than mid, then it can only be present in left subarray so we decrease our r pointer to mid - 1 
            } else if (a[m] > x) {
                e = m - 1;
// Else the element can only be present  in right subarray so we increase our l pointer to mid + 1
            } else {
              s = m + 1;
            }  
        }

        return -1;
    }

    public static void main(String args[])
    {

        int a[] = { 2, 3, 4, 10, 40 };
        int n = a.length;
        int x = 10;
      
        int res = binarySearch(a, 0, n - 1, x);

         System.out.println("Element to be searched is : "+ x); 

        if (res == -1)
            System.out.println("Element is not present in array");
        else
            System.out.println("Element is present at index: " + res);
    }
}    

