
// //@@@@@@@@@@@@@@@@@@@@@ CPP 
// #include <iostream>
// using namespace std;

// int main(){
//     int num[10], n, i, sum =0;
//     cout<<"Enter the number of element:";
//     cin>>n;
//     cout<<"Enter the elements of array\n";
//     for(i =0;i<n;i++){
//         cin>>num[i];
//         sum+=num[i];
//     }
// cout<<"Elements of array are\n";
// for(i=0;i<n;i++){
//     cout<<num[i]<<"\n";
// }
// cout<<"sum of elements="<<sum<<endl;
// return 0;
// }

// //@@@@@@@@@@@@@@@@@@@@@@find the largest and smallest element in array////////////////////////////////////////////


// #include <bits/stdc++.h>
// using namespace std;

// // Function to find the minimum
// // and maxximum of the array
// pair<int, int> findMinMax(int arr[], int n)
// {
//     int mini = arr[0];
//     int maxi = arr[0];

//     for (int i = 0; i < n; i++) {
//         if (arr[i] < mini) {
//             mini = arr[i];
//         }
//         else if (arr[i] > maxi) {
//             maxi = arr[i];
//         }
//     }
//     return { mini, maxi };
// }

// int main()
// {
//     int arr[] = { 1, 2, 3, 4, 5 };
//     int N = sizeof(arr) / sizeof(arr[0]);

//     // Function Call
//     pair<int, int> ans = findMinMax(arr, N);
//     cout << "Maximum is: " << ans.second << endl;
//     cout << "Minimum is: " << ans.first;
//     return 0;
// }

// //2nd method 
// // C++ code to implement the approach

// #include <bits/stdc++.h>
// using namespace std;

// // Function to find the minimum value
// int findMin(int arr[], int n)
// {
//     return *min_element(arr, arr + n);
// }

// // Function to find the maximum value
// int findMax(int arr[], int n)
// {
//     return *max_element(arr, arr + n);
// }

// // Driver code
// int main()
// {
//     int arr[] = { 1, 2, 3, 4, 5 };
//     int N = sizeof(arr) / sizeof(arr[0]);

//     // Function call
//     cout << "Maximum is: " << findMax(arr, N) << endl;
//     cout << "Minimum is: " << findMin(arr, N);
//     return 0;
// }

// //@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ C++ program to find the second largest element in the array using two traversals//////////////

// #include <iostream>
// #include <vector>
// using namespace std;

// // function to find the second largest element in the array
// int getSecondLargest(vector<int> &arr) {
//     int n = arr.size();

//     int largest = -1, secondLargest = -1;

//     // finding the largest element
//     for (int i = 0; i < n; i++) {
//         if (arr[i] > largest)
//             largest = arr[i];
//     }

//     // finding the second largest element
//     for (int i = 0; i < n; i++) {

//         // Update second largest if the current element is greater
//         // than second largest and not equal to the largest
//         if (arr[i] > secondLargest && arr[i] != largest) {
//             secondLargest = arr[i];
//         }
//     }
//     return secondLargest;
// }

// int main() {
//     vector<int> arr = {12, 35, 1, 10, 34, 1};
//     cout << getSecondLargest(arr);

//     return 0;
// }

// //@@@@@@@@@@@@@@@@@@@@@@@  prime number present in an array////////////////////////////////
// using namespace std;
// // Function to find if number is prime
// int checkPrime(int num){
//     if (num <= 1)
//       { return 0; }
//    // Check from 2 to half of arr[i]
//    for (int j = 2; j <= num/2; j++){
//       if (num % j == 0){
//          return 0;
//       }
//       return 1;
//    }
// }
// int main(){
//    int arr[] = { 1,3,5,4,8,13,11 };
//    int n = 7;
//    int count=0;
//    int isprime=0;
//    for(int i=0;i<n;i++){
//       isprime=checkPrime(arr[i]);
//       if(isprime==1)
//          count++;
//    }
//    cout<<"Count of number of primes in array : "<<count;
//    return 0;
// }

// //@@@@@@@@@@@@@@@@ Reverse the digit element of an array from its position///////////////////////////////
// #include <iostream>
// #include <vector>
// using namespace std;

// void reverseArray(vector<int> &arr) {
//     int n = arr.size();
    
//     // Iterate over the first half and 
//     // for every index i,
//     // swap arr[i] with arr[n - i - 1]
//     for(int i = 0; i < n/2; i++) {
//     	swap(arr[i], arr[n - i - 1]);
//     }
// }

// int main() {
//     vector<int> arr = { 1, 4, 3, 2, 6, 5 };

//     reverseArray(arr);
  
//     for(int i = 0; i < arr.size(); i++) 
//         cout << arr[i] << " ";
//     return 0;
// }

// //@@@@@@@@@@@ Sum of first and last digit of each element in an array/////////////////////////////////////

// #include <iostream>
// #include <vector>
// #include <cmath>
// using namespace std;

// vector<int> sumOfFirstAndLastDigit(const vector<int>& arr) {
//     vector<int> result;
//     for (int num : arr) {
//         int absNum = abs(num); // Handle negative numbers
//         string numStr = to_string(absNum);
//         int firstDigit = numStr[0] - '0'; // Convert char to int
//         int lastDigit = numStr[numStr.size() - 1] - '0'; // Convert char to int
//         result.push_back(firstDigit + lastDigit);
//     }
//     return result;
// }

// int main() {
//     vector<int> array = {123, 456, 789, 10, -345};
//     vector<int> sums = sumOfFirstAndLastDigit(array);

//     cout << "Sum of first and last digits: ";
//     for (int sum : sums) {
//         cout << sum << " ";
//     }
//     cout << endl;

//     return 0;
// }

// //@@@@@@@@@@@@@ Find the sum of largest and smallest element in an array/////////////////////////////////////////
// #include <iostream>
// #include <vector>
// #include <algorithm>
// using namespace std;

// int sumOfLargestAndSmallest(vector<int> arr) {
//     if (arr.empty()) return 0; // Handle empty array
//     int smallest = *min_element(arr.begin(), arr.end());
//     int largest = *max_element(arr.begin(), arr.end());
//     return smallest + largest;
// }

// int main() {
//     vector<int> array = {3, 1, 4, 1, 5, 9};
//     cout << "Sum of largest and smallest: " << sumOfLargestAndSmallest(array) << endl;
//     return 0;
// }
// //@@@@@@@@@@@@@@ sum of the digits of each element inn ana array///////////////////////////////////////
// #include <iostream>
// #include <vector>
// #include <cmath>
// using namespace std;

// vector<int> sumOfDigits(const vector<int>& arr) {
//     vector<int> result;
//     for (int num : arr) {
//         int sum = 0, n = abs(num);
//         while (n > 0) {
//             sum += n % 10;
//             n /= 10;
//         }
//         result.push_back(sum);
//     }
//     return result;
// }

// int main() {
//     vector<int> array = {123, 45, -67, 890};
//     vector<int> result = sumOfDigits(array);
//     for (int sum : result) {
//         cout << sum << " ";  // Output: 6 9 13 17
//     }
//     return 0;
// }

// //@@@@@@@@@@@@@@@@@@@@@@@ finding an element in an array//////////////////////////////

// #include <bits/stdc++.h>
// using namespace std;

// // Function to implement search operation
// int findElement(int arr[], int n, int key)
// {
//     int i;
//     for (i = 0; i < n; i++)
//         if (arr[i] == key)
//             return i;

//     // If the key is not found
//     return -1;
// }

// // Driver's Code
// int main()
// {
//     int arr[] = { 12, 34, 10, 6, 40 };
//     int n = sizeof(arr) / sizeof(arr[0]);

//     // Using a last element as search element
//     int key = 40;

//     // Function call
//     int position = findElement(arr, n, key);

//     if (position == -1)
//         cout << "Element not found";
//     else
//         cout << "Element Found at Position: "
//              << position + 1;

//     return 0;
// }

// //@@@@@@@@@@@@@@@@@average of elements in array////////////////////////////
// #include <iostream>
// #include <vector>
// using namespace std;

// double calculateAverage(const vector<int>& arr) {
//     if (arr.empty()) return 0; // Handle empty array
//     double sum = 0;
//     for (int num : arr) {
//         sum += num;
//     }
//     return sum / arr.size();
// }

// int main() {
//     vector<int> array = {10, 20, 30, 40, 50};
//     cout << "Average: " << calculateAverage(array) << endl;
//     return 0;
// }




//practice by sir 
// for(int i =0; i<n-1; i++){
//     for(int j=0;j<n-i-1;j++){
//         if(arr[j]>arr[j+1]){
//             swap(arr[j],arr[j+1])
//         }
//     }
// }
