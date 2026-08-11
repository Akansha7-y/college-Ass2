// Binary search 
//     public static int binarySearch(int arr[], int key){
//         int low = 0;
//         int high = arr.length-1;

//         while(low<=high){
//             int mid = (low+high) /2;
//             if(arr[mid]== key){
//                 return mid;
//             }
//              if (arr[mid] < key)
//                 low = mid + 1;
//             else
//                 high = mid - 1;
//         }
//         return -1;

//         }
//         public static void main(String[] args) {
//             int[] arr={1,5,8,9,23,67};
//             int key=9;
//             int result = binarySearch(arr, key);
//             System.out.println("index of array"+result);

//     }
    
// }


// Quick sort 

// public class ada1{
// static int partition (int arr[],int low, int high){
//     int pivot = arr[low];
//     int a= low+1; 
//     int b = high;
    
//     while(true){
//         while(a<=high && arr[a]<=pivot){
//             a++;
//         }
//         while(arr[b]>pivot){
//             b--;
//         }
//         if(a>=b){
//             break;
//         }

//         int temp=arr[a];
//         arr[a]=arr[b];
//         arr[b]=temp;
//     }

//         arr[low]=arr[b];
//         arr[b]=pivot;
//         return b;
//     }

//     static void quickSort(int arr[], int low, int high){
//         if(low<high){
//             int p= partition (arr, low, high);
//             quickSort(arr, low, p-1);
//             quickSort(arr, p+1, high);
//         }
//     }
//     public static void main(String[] args){
//         int arr[]= {35,50,15,25,80,20,90,45};
//         quickSort(arr, 0, arr.length-1);
//         System.out.println("Sorted array:");
//         for(int x:arr){
//             System.out.print(x+" " );
//         }
//     }
// }

// MERGE SORT

// public class ada1{
//     public static void mergeSort(int[]A, int start , int end){
//         if(start<end){
//             int q=(start+end)/2;

//             mergeSort(A, start, q);
//             mergeSort(A, q+1, end);
//             merge(A,start,q,end);
//         }
//     }
//     public static void merge(int[]A, int start, int q, int end){
//         int n1 = q-start+1;
//         int n2 = end-q;

//         int[]L = new int[n1];
//         int[]R = new int[n2];

//         for(int i =0; i<n1; i++){
//             L[i]= A[start+i];
//         }

//         for(int j=0; j<n2;j++){
//             R[j]=A[q+1+j];
//         }

//         int i =0, j=0, k=start;

//         while(i<n1&& j<n2){
//             if(L[i]<=R[j]){
//                 A[k]=L[i];
//                 i++;
//             }else{
//                 A[k]=R[j];
//                 j++;
//             }
//             k++;
//         }

//             while(i<n1){
//                 A[k]=L[i];
//                 i++;
//                 k++;
//             }
//             while(j<n2){
//                 A[k]=R[j];
//                 j++;
//                 k++;
//             }
//         }

//         public static void main(String[] args){
//             int[]A = {8,6,34,56,8};

//             mergeSort(A,0,A.length-1);

//             System.out.println("Sorted array");
//             for(int i=0; i<A.length;i++){
//                 System.out.print(A[i]+" ");
//             }
//         }
//     }

    // Inseration sort
//     public class ada1{
//         public void InserationSort(int[] arr) {
//         int n = arr.length;

//         for (int i = 1; i < n; i++) {
//             int key = arr[i];
//             int j = i - 1;

//             // shift elements
//             while (j >= 0 && arr[j] > key) {
//                 arr[j + 1] = arr[j];
//                 j--;
//             }

//             arr[j + 1] = key;
//         }
//     }
//     public static void main(String[] args) {
//         ada1 sorted = new ada1();
//         int[] arr = {1,8,5,0,3,7,8};
//         sorted.InserationSort(arr);
//         for(int nums : arr){
//             System.out.print(nums + " ");
//         }
        
//     }

// }

// bubble sort
// public class ada1{
// public  void bubbleSort(int[] arr) {
//         int n = arr.length;

//         for (int i = 0; i < n - 1; i++) {
//             for (int j = 0; j < n - i - 1; j++) {
//                 if (arr[j] > arr[j + 1]) {
//                     // swap
//                     int temp = arr[j];
//                     arr[j] = arr[j + 1];
//                     arr[j + 1] = temp;
//                 }
//             }
//         }
//     }
//             public static void main(String[] args){
//                 ada1 sorted = new ada1();
//                 int[] arr  = {1,4,665,25,89,16};
//                 sorted.bubbleSort(arr);
//                 for(int nums: arr){
//                     System.out.print( nums+" ");
              
//         }
//     }
// }
//  Fractional knapsack

// import java.util.Arrays;
// import java.util.Comparator;

// class Item{
//     int profit;
//     int weight;
//     double ratio;

//     Item(int profit, int weight){
//         this.profit = profit;
//         this.weight = weight;
//         this.ratio = (double)profit/weight;
//     }
// }
// public class ada1{
//     public static double getMaxProfit(Item[]items, int capacity){
//         Arrays.sort(items, new Comparator<Item>() {
//             @Override
//             public int compare(Item o1, Item o2){
//                 if(o2.ratio>o1.ratio){
//                     return 1;
//                 }else if(o2.ratio<o1.ratio){
//                     return -1;
//                 }else return 0;

//             }
//         });
//         double totalProfit= 0.0;
//         int remainingCapacity = capacity;

//         for(Item item:items){
//             if(item.weight <= remainingCapacity){
//                 totalProfit+=item.profit;
//                 remainingCapacity-=item.weight;

//             }else{
//                 double fraction =(double)remainingCapacity/item.weight;
//                 totalProfit+=item.profit*fraction;
//                 break;
//             }
//         }
//         return totalProfit;
//     }

//     public static void main(String[] args) {
//         int[] profits = {60, 100, 120};
//         int[] weights = {10,20, 30};
//         int capacity= 50;
//         int n = profits.length;

//         Item[]items = new Item[n];
//         for(int i =0; i<n; i++){
//             items[i]= new Item(profits[i], weights[i]);
//         }
//         double maxProfit= getMaxProfit(items, capacity);
//         System.out.println("Maximum Profit="+maxProfit);
//     }
// }

// Prims algo
// class PrimsAlgorithm{
//     int minKey(int key[], boolean mstSet[], int V){
//         int min = Integer.MAX_VALUE;
//         int minIndex= -1;

//         for(int v=0; v<V; v++){
//             if(mstSet[v]==false&&key[v]<min){
//                 min = key[v];
//                 minIndex= v;
//             }
//         }
//         return minIndex;
//     }

//     void printMST(int parent[], int graph[], int V){
//         System.out.println("Edge\tWeight");
//         for(int i = 1;i<V; i++){
//             System.out.println(parent[i]+"-"+i+"\t"+ graph[i][parent[i]]);   
//         }
//     }
    
//     void primMST(int graph[][], int V) {

//         int parent[] = new int[V];     
//         int key[] = new int[V];        
//         boolean mstSet[] = new boolean[V]; 

//         for (int i = 0; i < V; i++) {
//             key[i] = Integer.MAX_VALUE;
//             mstSet[i] = false;
//         }

//         key[0] = 0;
//         parent[0] = -1; 

//         for (int count = 0; count < V - 1; count++) {

//             int u = minKey(key, mstSet, V);
//             mstSet[u] = true;

//             for (int v = 0; v < V; v++) {
//                 if (graph[u][v] != 0 && mstSet[v] == false && graph[u][v] < key[v]) {
//                     parent[v] = u;
//                     key[v] = graph[u][v];
//                 }
//             }
//         }

//         printMST(parent,graph,V);
//     }

//     public static void main(String[] args) {
//         PrimsAlgorithm obj = new PrimsAlgorithm();
//         int V = 5;

//         int graph[][] = {
//             {0, 2, 0, 6, 0},
//             {2, 0, 3, 8, 5},
//             {0, 3, 0, 0, 7},
//             {6, 8, 0, 0, 9},
//             {0, 5, 7, 9, 0}
//         };

//         obj.primMST(graph, V);
//     }
// }







// import java.util.*;

// class Kruskal {

//     static class Edge implements Comparable<Edge> {
//         int src, dest, weight;

//         Edge(int s, int d, int w) {
//             src = s;
//             dest = d;
//             weight = w;
//         }

//         // Sort edges by weight
//         public int compareTo(Edge other) {
//             return this.weight - other.weight;
//         }
//     }

//     // Disjoint Set (Union-Find)
//     static class DSU {
//         int[] parent, rank;

//         DSU(int n) {
//             parent = new int[n];
//             rank = new int[n];
//             for (int i = 0; i < n; i++) {
//                 parent[i] = i;
//             }
//         }

//         int find(int x) {
//             if (parent[x] != x)
//                 parent[x] = find(parent[x]); // path compression
//             return parent[x];
//         }

//         void union(int x, int y) {
//             int px = find(x);
//             int py = find(y);

//             if (px != py) {
//                 if (rank[px] < rank[py]) {
//                     parent[px] = py;
//                 } else if (rank[px] > rank[py]) {
//                     parent[py] = px;
//                 } else {
//                     parent[py] = px;
//                     rank[px]++;
//                 }
//             }
//         }
//     }

//     public static void kruskalMST(int V, List<Edge> edges) {
//         Collections.sort(edges); // sort edges by weight
//         DSU dsu = new DSU(V);

//         int mstWeight = 0;
//         System.out.println("Edges in MST:");

//         for (Edge e : edges) {
//             int x = dsu.find(e.src);
//             int y = dsu.find(e.dest);

//             if (x != y) {
//                 System.out.println(e.src + " - " + e.dest + " : " + e.weight);
//                 mstWeight += e.weight;
//                 dsu.union(x, y);
//             }
//         }

//         System.out.println("Total weight of MST = " + mstWeight);
//     }

//     public static void main(String[] args) {
//         int V = 4; // number of vertices
//         List<Edge> edges = new ArrayList<>();

//         edges.add(new Edge(0, 1, 10));
//         edges.add(new Edge(0, 2, 6));
//         edges.add(new Edge(0, 3, 5));
//         edges.add(new Edge(1, 3, 15));
//         edges.add(new Edge(2, 3, 4));

//         kruskalMST(V, edges);
//     }
// }

// }



// DIJKASTRA 
// import java.util.*;

// class Graph {
//     int V;
//     List<List<Edge>> adjList;

//     static class Edge {
//         int dest, weight;
//         Edge(int dest, int weight) {
//             this.dest = dest;
//             this.weight = weight;
//         }
//     }

//     Graph(int V) {
//         this.V = V;
//         adjList = new ArrayList<>();
//         for (int i = 0; i < V; i++) {
//             adjList.add(new ArrayList<>());
//         }
//     }

//     void addEdge(int src, int dest, int weight) {
//         adjList.get(src).add(new Edge(dest, weight));
//     }

//     void dijkstra(int src) {
//         int[] dist = new int[V];
//         Arrays.fill(dist, Integer.MAX_VALUE);
//         dist[src] = 0;

//         PriorityQueue<Edge> pq = new PriorityQueue<>((a, b) -> a.weight - b.weight);
//         pq.add(new Edge(src, 0));

//         while (!pq.isEmpty()) {
//             Edge curr = pq.poll();
//             for (Edge neighbor : adjList.get(curr.dest)) {
//                 if (dist[neighbor.dest] > dist[curr.dest] + neighbor.weight) {
//                     dist[neighbor.dest] = dist[curr.dest] + neighbor.weight;
//                     pq.add(new Edge(neighbor.dest, dist[neighbor.dest]));
//                 }
//             }
//         }

//         System.out.println("Vertex\tDistance");
//         for (int i = 0; i < V; i++) {
//             System.out.println(i + "\t" + dist[i]);
//         }
//     }
// }

// public class ada1 {
//     public static void main(String[] args) {
//         Graph graph = new Graph(5);
//         graph.addEdge(0, 1, 4);
//         graph.addEdge(0, 2, 1);
//         graph.addEdge(1, 3, 1);
//         graph.addEdge(2, 1, 2);
//         graph.addEdge(2, 3, 5);
//         graph.addEdge(3, 4, 3);

//         graph.dijkstra(0);
//     }
// }


// BELLMAN FORD

// import java.util.*;
// class BellmanFord{
//     static class Edge{
//         int src, dest, weight;

//          Edge(int s , int d, int w) {
//             src= s;
//             dest = d;
//             weight = w;
//         }

//     }
//     public static void BellmanFord(List<Edge>edges, int V, int source){
//         int[] dist = new int[V];
//         Arrays.fill(dist, Integer.MAX_VALUE);
//         dist[source]=0;

//         for(int i =1; i<V; i++){
//             for(Edge edge:edges){
//                 if(dist[edge.src]!= Integer.MAX_VALUE && dist[edge.src]+edge.weight < dist[edge.dest]){
//                     dist[edge.dest]= dist[edge.src]+edge.weight;
//                 }
//             }
//         }

//         for(Edge edge:edges){
//             if(dist[edge.src]!= Integer.MAX_VALUE && dist[edge.src]+edge.weight < dist[edge.dest]){
//                 System.out.println("Graph conatins negative weight cycle");
//                 return;

//             }
//         }
//         for(int i =0; i<V; i++){
//             System.out.println("Distance from source to" + 
//                 i + "is" + dist[i]);
//         }
//     }
//     public static void main(String[] args){
//         int V=5;
//         List<Edge>edges = new ArrayList<>();

//         edges.add(new Edge(0, 1,-1));
//         edges.add(new Edge(0, 2,4));
//         edges.add(new Edge(1, 2,3));
//         edges.add(new Edge(1, 3,2));
//         edges.add(new Edge(1, 4,2));
//         edges.add(new Edge(3, 2,5));
//         edges.add(new Edge(3, 1,1));
      
//         BellmanFord(edges, V, 0);
//     }

// }

//                   lcs

// public class ada1{
//     public static void  main (String [] args){
//         String s1 = "AGTAB";
//         String s2 = "GXTAYB";
//         int n = s1.length();
//         int m = s2.length();

//         int[][] dp = new int[n+1][m+1];
//         for(int i=1; i<=n; i++) {
//             for(int j=1; j<=m; j++) {
//                 if(s1.charAt(i-1) == s2.charAt(j-1)) {
//                     dp[i][j] = dp[i-1][j-1] + 1;
//                 } else {
//                     dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
//                 }
//             }
//         }

   
//         System.out.println("LCS Length:" + dp[n][m]);

//     }

// }

// FLOUD WARSHAL 
public class ada1 { // time -complexity 0(n^3)

    final static int INF = 99999; // Represents infinity  integer.next_value bhi likh skte hai

    public static void floydWarshall(int[][] graph, int V) {
        int[][] dist = new int[V][V];

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                dist[i][j] = graph[i][j];
            }
        }

        for (int k = 0; k < V; k++) {  //0(n)
            for (int i = 0; i < V; i++) { //0(n)
                for (int j = 0; j < V; j++) {//0(n)
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        printSolution(dist, V);
    }

    public static void printSolution(int[][] dist, int V) {
        System.out.println("Shortest distance matrix:");
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (dist[i][j] == INF)
                    System.out.print("INF ");
                else
                    System.out.print(dist[i][j] + " ");
            }
            System.out.print
        }
    }

    public static void main(String[] args) {
        int V = 4;

        int[][] graph = {
            {0, 5, INF, 10},
            {INF, 0, 3, INF},
            {INF, INF, 0, 1},
            {INF, INF, INF, 0}
        };

        floydWarshall(graph, V);
    }
}