
// public class fibonacci{
//     static int fib(int n)
//     {
        
//         if (n <= 1)
//             return n;

       
//         return fib(n - 1) + fib(n - 2);
//     }

  
//     public static void main(String args[])
//     {
        
//         int N = 3;

      
//         for (int i = 0; i < N; i++) {

//             System.out.print(fib(i) + " ");
//         }
//     }
// }


// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
//  for(int i =0; i<n; i++){
        //     for(int j = 0; j<m; j++){
        //         if(mat[i][j]== Target){
        //             return(i,j);
        //         }
        //     }
        // }
        // return(-1,-1);
//  }

//  @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
// class Solution {
//     public void rotate(int[][] matrix) {
//         for (int i = 0, j = matrix.length - 1; i < j; ++i, --j) {
//       int[] temp = matrix[i];
//       matrix[i] = matrix[j];
//       matrix[j] = temp;
//     }

//     for (int i = 0; i < matrix.length; ++i)
//       for (int j = i + 1; j < matrix.length; ++j) {
//         final int temp = matrix[i][j];
//         matrix[i][j] = matrix[j][i];
//         matrix[j][i] = temp;
//       }
//   }
// } 
   

   
// class Solution {
//   public void rotate(int[][] matrix) {
//     int n = matrix.length;
//     for (int i = 0; i  <  (n + 1) / 2; i++) {
//       for (int j = 0; j  <  n / 2; j++) {
//         int temp = matrix[n - 1 - j][i];
//         matrix[n - 1 - j][i] = matrix[n - 1 - i][n - j - 1];
//         matrix[n - 1 - i][n - j - 1] = matrix[j][n - 1 - i];
//         matrix[j][n - 1 - i] = matrix[i][j];
//         matrix[i][j] = temp;
//       }
//     }
//   }
// }



// class Solution {
//     public void rotate(int[][] matrix) {
//         if (matrix == null || matrix.length == 0) {
//             return;
//         }

//         int rows = matrix.length;
//         int cols = matrix[0].length;
//         // Reverse top to down
//         for (int i = 0; i < rows / 2; i++) {
//             for (int j = 0; j < cols; j++) {
//                 int temp = matrix[i][j];
//                 matrix[i][j] = matrix[rows-i-1][j];
//                 matrix[rows-i-1][j] = temp;
//             }
//         }
//         // Swap the symmetry
//         for (int i = 0; i < rows; i++) {
//             for (int j = i; j < cols; j++) {
//                 int temp = matrix[i][j];
//                 matrix[i][j] = matrix[j][i];
//                 matrix[j][i] = temp;
//             }
//         }
//     }
// }

// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// import java.util.*;
// public class fibonacci {
//       int val;
//       TreeNode left;
//       TreeNode right;
//       fibonacci() {}
//       fibonacci(int val) { 
//         this.val = val; 
//     }
//       fibonacci(int val, TreeNode left, TreeNode right) {
//           this.val = val;
//           this.left = left;
//           this.right = right;
//       }
//  }
//  class fibonaci {
//     public List<List<Integer>> levelOrder(TreeNode root) {
//         List<List<Integer>> result = new ArrayList<>();
//         if (root == null) {
//             return result;
//             }

//         Queue<TreeNode> queue = new LinkedList<>();
//         queue.offer(root);

//         while (!queue.isEmpty()) {
//             int size = queue.size(); 
//             List<Integer> level = new ArrayList<>();

//             for (int i = 0; i < size; i++) {
//                 TreeNode node = queue.poll();
//                 level.add(node.val);

//                 if (node.right != null) {
//                     queue.offer(node.right);
//                 }

//                 if (node.left != null) {
//                     queue.offer(node.left);
//                 }
//             }

//             result.add(level);
//         }

//         return result;
//     }
// }


