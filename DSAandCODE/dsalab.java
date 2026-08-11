// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@4444444444444444444444444444444444444444444444@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
// import java.util.Scanner;
// // ================= Stack Using Array =================
// class StackArray {
//     int arr[];
//     int top, size;
//     StackArray(int size) {
//         this.size = size;
//         arr = new int[size];
//         top = -1;
//     }
//     void push(int value) {
//         if (top == size - 1) {
//             System.out.println("Stack Overflow!");
//         } else {
//             arr[++top] = value;
//             System.out.println("Pushed: " + value);
//         }
//     }
//     void pop() {
//         if (top == -1) {
//             System.out.println("Stack Underflow!");
//         } else {
//             System.out.println("Popped: " + arr[top--]);
//         }
//     }
//     void display() {
//         if (top == -1) {
//             System.out.println("Stack is Empty!");
//         } else {
//             System.out.print("Stack (Array): ");
//             for (int i = 0; i <= top; i++)
//                 System.out.print(arr[i] + " ");
//             System.out.println();
//         }
//     }
// }
// // ================= Stack Using Linked List =================
// class StackLinkedList {
//     class Node {
//         int data;
//         Node next;
//         Node(int d) { data = d; }
//     }
//     Node top = null;
//     void push(int value) {
//         Node newNode = new Node(value);
//         newNode.next = top;
//         top = newNode;
//         System.out.println("Pushed: " + value);
//     }
//     void pop() {
//         if (top == null) {
//             System.out.println("Stack Underflow!");
//         } else {
//             System.out.println("Popped: " + top.data);
//             top = top.next;
//         }
//     }
//     void display() {
//         if (top == null) {
//             System.out.println("Stack is Empty!");
//         } else {
//             System.out.print("Stack (Linked List): ");
//             Node temp = top;
//             while (temp != null) {
//                 System.out.print(temp.data + " ");
//                 temp = temp.next;
//             }
//             System.out.println();
//         }
//     }
// }
// // ================= Queue Using Array =================
// class QueueArray {
//     int arr[];
//     int front, rear, size;
//     QueueArray(int size) {
//         this.size = size;
//         arr = new int[size];
//         front = rear = -1;
//     }
//     void enqueue(int value) {
//         if (rear == size - 1) {
//             System.out.println("Queue Overflow!");
//         } else {
//             if (front == -1) front = 0;
//             arr[++rear] = value;
//             System.out.println("Enqueued: " + value);
//         }
//     }
//     void dequeue() {
//         if (front == -1 || front > rear) {
//             System.out.println("Queue Underflow!");
//         } else {
//             System.out.println("Dequeued: " + arr[front++]);
//         }
//     }
//     void display() {
//         if (front == -1 || front > rear) {
//             System.out.println("Queue is Empty!");
//         } else {
//             System.out.print("Queue (Array): ");
//             for (int i = front; i <= rear; i++)
//                 System.out.print(arr[i] + " ");
//             System.out.println();
//         }
//     }
// }
// // ================= Queue Using Linked List =================
// class QueueLinkedList {
//     class Node {
//         int data;
//         Node next;

//         Node(int d) { data = d; }
//     }
//     Node front = null, rear = null;
//     void enqueue(int value) {
//         Node newNode = new Node(value);
//         if (rear == null) {
//             front = rear = newNode;
//         } else {
//             rear.next = newNode;
//             rear = newNode;
//         }
//         System.out.println("Enqueued: " + value);
//     }
//     void dequeue() {
//         if (front == null) {
//             System.out.println("Queue Underflow!");
//         } else {
//             System.out.println("Dequeued: " + front.data);
//             front = front.next;
//             if (front == null) rear = null;
//         }
//     }
//     void display() {
//         if (front == null) {
//             System.out.println("Queue is Empty!");
//         } else {
//             System.out.print("Queue (Linked List): ");
//             Node temp = front;
//             while (temp != null) {
//                 System.out.print(temp.data + " ");
//                 temp = temp.next;
//             }
//             System.out.println();
//         }
//     }
// }
// // ================= MAIN PROGRAM =================
// public class dsalab {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         StackArray sa = new StackArray(5);
//         StackLinkedList sll = new StackLinkedList();
//         QueueArray qa = new QueueArray(5);
//         QueueLinkedList qll = new QueueLinkedList();
//         while (true) {
//             System.out.println("\n===== MENU =====");
//             System.out.println("1. Stack Array - Push");
//             System.out.println("2. Stack Array - Pop");
//             System.out.println("3. Stack Array - Display");
//             System.out.println("4. Stack Linked List - Push");
//             System.out.println("5. Stack Linked List - Pop");
//             System.out.println("6. Stack Linked List - Display");
//             System.out.println("7. Queue Array - Enqueue");
//             System.out.println("8. Queue Array - Dequeue");
//             System.out.println("9. Queue Array - Display");
//             System.out.println("10. Queue Linked List - Enqueue");
//             System.out.println("11. Queue Linked List - Dequeue");
//             System.out.println("12. Queue Linked List - Display");
//             System.out.println("13. Exit");

//             System.out.print("Enter choice: ");
//             int ch = sc.nextInt();
//             int val;
//             switch (ch) {
//                 case 1:
//                     System.out.print("Enter value: ");
//                     val = sc.nextInt();
//                     sa.push(val);
//                     break;

//                 case 2:
//                     sa.pop();
//                     break;

//                 case 3:
//                     sa.display();
//                     break;

//                 case 4:
//                     System.out.print("Enter value: ");
//                     val = sc.nextInt();
//                     sll.push(val);
//                     break;

//                 case 5:
//                     sll.pop();
//                     break;

//                 case 6:
//                     sll.display();
//                     break;

//                 case 7:
//                     System.out.print("Enter value: ");
//                     val = sc.nextInt();
//                     qa.enqueue(val);
//                     break;

//                 case 8:
//                     qa.dequeue();
//                     break;

//                 case 9:
//                     qa.display();
//                     break;

//                 case 10:
//                     System.out.print("Enter value: ");
//                     val = sc.nextInt();
//                     qll.enqueue(val);
//                     break;

//                 case 11:
//                     qll.dequeue();
//                     break;

//                 case 12:
//                     qll.display();
//                     break;

//                 case 13:
//                     System.out.println("Program Ended!");
//                     sc.close();
//                     return;

//                 default:
//                     System.out.println("Invalid Choice!");
//             }
//         }
//     }
// }
// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@5555555555555555555555555555555555555555@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
// import java.util.Stack;
// public class dsalab {
//     // Function to evaluate a postfix expression
//     public static int evaluatePostfix(String exp) {
//         Stack<Integer> stack = new Stack<>();
//         for (int i = 0; i < exp.length(); i++) {
//             char ch = exp.charAt(i);
//             // If operand, push it into the stack
//             if (Character.isDigit(ch)) {
//                 stack.push(ch - '0');   // convert char to int
//             }
//             // If operator, pop two values and apply the operator
//             else {
//                 int val2 = stack.pop();
//                 int val1 = stack.pop();
//                 switch (ch) {
//                     case '+':
//                         stack.push(val1 + val2);
//                         break;
//                     case '-':
//                         stack.push(val1 - val2);
//                         break;
//                     case '*':
//                         stack.push(val1 * val2);
//                         break;
//                     case '/':
//                         stack.push(val1 / val2);
//                         break;
//                     case '%':
//                         stack.push(val1 % val2);
//                         break;
//                     default:
//                         System.out.println("Invalid operator: " + ch);
//                 }
//             }
//         }
//         // Result is the only element left in stack
//         return stack.pop();
//     }

//     public static void main(String[] args) {
//         String expression = "53+82-*";  
//         // Example: 5 3 + 8 2 - * = (5+3)*(8-2) = 8 * 6 = 48

//         int result = evaluatePostfix(expression);

//         System.out.println("Postfix Expression: " + expression);
//         System.out.println("Result: " + result);
//     }
// }
// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@6666666666666666666666666666666666666666666@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
// import java.util.Scanner;

// public class dsalab {
//     // -------- Linear Search --------
//     public static int linearSearch(int[] arr, int key) {
//         for (int i = 0; i < arr.length; i++) {
//             if (arr[i] == key)
//                 return i; // return index
//         }
//         return -1; // not found
//     }
//     // -------- Binary Search --------
//     public static int binarySearch(int[] arr, int key) {
//         int low = 0, high = arr.length - 1;

//         while (low <= high) {
//             int mid = (low + high) / 2;

//             if (arr[mid] == key)
//                 return mid;

//             if (arr[mid] < key)
//                 low = mid + 1;
//             else
//                 high = mid - 1;
//         }
//         return -1; // not found
//     }

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter number of elements: ");
//         int n = sc.nextInt();
//         int[] arr = new int[n];
//         System.out.println("Enter elements: ");
//         for (int i = 0; i < n; i++)
//             arr[i] = sc.nextInt();
//         System.out.print("Enter element to search: ");
//         int key = sc.nextInt();

//         // ---- Linear Search ----
//         int linPos = linearSearch(arr, key);
//         if (linPos == -1)
//             System.out.println("Linear Search: Element not found.");
//         else
//             System.out.println("Linear Search: Found at index " + linPos);

//         // ---- Binary Search requires sorted array ----
//         java.util.Arrays.sort(arr);

//         int binPos = binarySearch(arr, key);
//         if (binPos == -1)
//             System.out.println("Binary Search: Element not found.");
//         else
//             System.out.println("Binary Search: Found at index (after sorting) " + binPos);
//     }
// }
// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@7777777777777777777777777777777777777@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
// import java.util.Scanner;

// public class dsalab {
//     // ----------- Bubble Sort -----------
//     public static void bubbleSort(int[] arr) {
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
//     // ----------- Selection Sort -----------
//     public static void selectionSort(int[] arr) {
//         int n = arr.length;

//         for (int i = 0; i < n - 1; i++) {
//             int minIndex = i;

//             for (int j = i + 1; j < n; j++) {
//                 if (arr[j] < arr[minIndex])
//                     minIndex = j;
//             }
//             // swap
//             int temp = arr[minIndex];
//             arr[minIndex] = arr[i];
//             arr[i] = temp;
//         }
//     }
//     // ----------- Insertion Sort -----------
//     public static void insertionSort(int[] arr) {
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
//     // ----------- Display Array -----------
//     public static void display(int[] arr) {
//         for (int x : arr)
//             System.out.print(x + " ");
//         System.out.println();
//     }

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter number of elements: ");
//         int n = sc.nextInt();

//         int[] arr = new int[n];

//         System.out.println("Enter array elements:");
//         for (int i = 0; i < n; i++)
//             arr[i] = sc.nextInt();

//         System.out.println("\nOriginal Array:");
//         display(arr);

//         int[] bubbleArr = arr.clone();
//         bubbleSort(bubbleArr);
//         System.out.println("After Bubble Sort:");
//         display(bubbleArr);

//         int[] selectionArr = arr.clone();
//         selectionSort(selectionArr);
//         System.out.println("After Selection Sort:");
//         display(selectionArr);

//         int[] insertionArr = arr.clone();
//         insertionSort(insertionArr);
//         System.out.println("After Insertion Sort:");
//         display(insertionArr);

//         sc.close();
//     }
// }
// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@88888888888888888888888888888888@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
// Node class
class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}
// Binary Tree class
class BinaryTree {
    Node root;

    BinaryTree() {
        root = null;
    }
    // -------- Insert Node --------
    public void insert(int data) {
        root = insertRec(root, data);
    }

    private Node insertRec(Node root, int data) {
        if (root == null) {
            root = new Node(data);
            return root;
        }

        if (data < root.data)
            root.left = insertRec(root.left, data);
        else
            root.right = insertRec(root.right, data);
        return root;
    }
    // -------- Preorder Traversal --------
    public void preorder(Node node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }
    // -------- Inorder Traversal --------
    public void inorder(Node node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }
    // -------- Postorder Traversal --------
    public void postorder(Node node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }
    // -------- Level Order Traversal --------
    public void levelOrder() {
        if (root == null) return;

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node temp = queue.poll();
            System.out.print(temp.data + " ");

            if (temp.left != null)
                queue.add(temp.left);
            if (temp.right != null)
                queue.add(temp.right);
        }
    }
}
public class dsalab {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinaryTree tree = new BinaryTree();

        int choice, val;

        while (true) {
            System.out.println("\n===== Binary Tree Menu =====");
            System.out.println("1. Insert Node");
            System.out.println("2. Preorder Traversal");
            System.out.println("3. Inorder Traversal");
            System.out.println("4. Postorder Traversal");
            System.out.println("5. Level Order Traversal");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    val = sc.nextInt();
                    tree.insert(val);
                    break;

                case 2:
                    System.out.print("Preorder: ");
                    tree.preorder(tree.root);
                    System.out.println();
                    break;

                case 3:
                    System.out.print("Inorder: ");
                    tree.inorder(tree.root);
                    System.out.println();
                    break;

                case 4:
                    System.out.print("Postorder: ");
                    tree.postorder(tree.root);
                    System.out.println();
                    break;

                case 5:
                    System.out.print("Level Order: ");
                    tree.levelOrder();
                    System.out.println();
                    break;

                case 6:
                    System.out.println("Exiting Program...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}














// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@111111111111111111111111111111111111111111111111111111@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
// import java.util.Scanner;
// public class dsalab {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int[] arr = new int[100];  // fixed-size array
//         int n, i, pos, value;
// //input array
//         System.out.print("Enter number of elements: ");
//         n = sc.nextInt();

//         System.out.println("Enter " + n + " elements:");
//         for (i = 0; i < n; i++) {
//             arr[i] = sc.nextInt();
//         }
//         // ---- Append ----
//         System.out.print("\nEnter value to append: ");
//         value = sc.nextInt();
//         arr[n] = value;  // append at end
//         n++;

//         System.out.println("Array after appending:");
//         for (i = 0; i < n; i++) {
//             System.out.print(arr[i] + " ");
//         }
//         // ---- Insertion ----
//         System.out.print("\n\nEnter insertion position (1 to " + (n + 1) + "): ");
//         pos = sc.nextInt();

//         System.out.print("Enter value to insert: ");
//         value = sc.nextInt();
//         // shift elements right
//         for (i = n; i >= pos; i--) {
//             arr[i] = arr[i - 1];
//         }
//         arr[pos - 1] = value;
//         n++;

//         System.out.println("Array after insertion:");
//         for (i = 0; i < n; i++) {
//             System.out.print(arr[i] + " ");
//         }
//         // ---- Deletion ----
//         System.out.print("\n\nEnter deletion position (1 to " + n + "): ");
//         pos = sc.nextInt();
//         // shift elements left
//         for (i = pos - 1; i < n - 1; i++) {
//             arr[i] = arr[i + 1];
//         }
//         n--;

//         System.out.println("Array after deletion:");
//         for (i = 0; i < n; i++) {
//             System.out.print(arr[i] + " ");
//         }

//         sc.close();
//     }
// }
// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@22222222222222222222222222222222222222222222@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
// import java.util.Scanner;

// public class dsalab {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter size of array: ");
//         int n = sc.nextInt();

//         int[] arr = new int[n];   // create array of size n
//         //Time complexity estimation
//         int operations = 0;

//         for (int i = 0; i < n; i++) {
//             arr[i] = i;  
//             operations++;
//         }
//         System.out.println("\nEstimated time complexity:");
//         System.out.println("Operations performed: " + operations);
//         System.out.println("Time Complexity: O(n)");

//         // ---- Space Complexity Estimation ----
//         int arraySpace = n * 4;
//         int variableSpace = 4 * 3 + 4;  

//         System.out.println("\nSpace used by array: " + arraySpace + " bytes");
//         System.out.println("Space used by variables: " + variableSpace + " bytes");
//         System.out.println("Space Complexity: O(n)");

//         sc.close();
//     }
// }
// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@33333333333333333333333333333333333333333333333@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
// import java.util.Scanner;
// class Node {
//     int data;
//     Node next;

//     Node(int data) {
//         this.data = data;
//         this.next = null;
//     }
// }
// // Singly Linked List class
// class SinglyLinkedList {
//     Node head = null;
//     public void insertAtBeginning(int value) {
//         Node newNode = new Node(value);
//         newNode.next = head;
//         head = newNode;
//         System.out.println("Inserted " + value + " at the beginning.");
//     }
//     public void insertAtEnd(int value) {
//         Node newNode = new Node(value);
//         if (head == null) {
//             head = newNode;
//             System.out.println("Inserted " + value + " at the end.");
//             return;
//         }

//         Node temp = head;
//         while (temp.next != null) {
//             temp = temp.next;
//         }
//         temp.next = newNode;
//         System.out.println("Inserted " + value + " at the end.");
//     }
//     public void insertAtPosition(int value, int pos) {
//         Node newNode = new Node(value);

//         if (pos == 1) {
//             newNode.next = head;
//             head = newNode;
//             System.out.println("Inserted " + value + " at position " + pos);
//             return;
//         }

//         Node temp = head;
//         for (int i = 1; i < pos - 1 && temp != null; i++) {
//             temp = temp.next;
//         }

//         if (temp == null) {
//             System.out.println("Position out of range!");
//             return;
//         }

//         newNode.next = temp.next;
//         temp.next = newNode;
//         System.out.println("Inserted " + value + " at position " + pos);
//     }
//     public void deleteBeginning() {
//         if (head == null) {
//             System.out.println("List is empty!");
//             return;
//         }

//         System.out.println("Deleted " + head.data + " from beginning.");
//         head = head.next;
//     }
//     public void deleteEnd() {
//         if (head == null) {
//             System.out.println("List is empty!");
//             return;
//         }

//         if (head.next == null) {
//             System.out.println("Deleted " + head.data + " from end.");
//             head = null;
//             return;
//         }

//         Node temp = head;
//         Node prev = null;

//         while (temp.next != null) {
//             prev = temp;
//             temp = temp.next;
//         }

//         System.out.println("Deleted " + temp.data + " from end.");
//         prev.next = null;
//     }
//     public void deleteAtPosition(int pos) {
//         if (head == null) {
//             System.out.println("List is empty!");
//             return;
//         }

//         if (pos == 1) {
//             deleteBeginning();
//             return;
//         }

//         Node temp = head;
//         Node prev = null;

//         for (int i = 1; i < pos && temp != null; i++) {
//             prev = temp;
//             temp = temp.next;
//         }

//         if (temp == null) {
//             System.out.println("Position out of range!");
//             return;
//         }

//         System.out.println("Deleted " + temp.data + " from position " + pos);
//         prev.next = temp.next;
//     }
//     public void search(int key) {
//         Node temp = head;
//         int pos = 1;

//         while (temp != null) {
//             if (temp.data == key) {
//                 System.out.println("Element " + key + " found at position " + pos);
//                 return;
//             }
//             temp = temp.next;
//             pos++;
//         }

//         System.out.println("Element " + key + " not found!");
//     }
//     public void display() {
//         if (head == null) {
//             System.out.println("List is empty!");
//             return;
//         }

//         Node temp = head;
//         System.out.print("Linked List: ");

//         while (temp != null) {
//             System.out.print(temp.data + " -> ");
//             temp = temp.next;
//         }
//         System.out.println("NULL");
//     }
// }
// public class dsalab {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         SinglyLinkedList list = new SinglyLinkedList();
//         int choice, value, pos;

//         while (true) {
//             System.out.println("\n--- Singly Linked List Menu ---");
//             System.out.println("1. Insert at Beginning");
//             System.out.println("2. Insert at End");
//             System.out.println("3. Insert at Position");
//             System.out.println("4. Delete Beginning");
//             System.out.println("5. Delete End");
//             System.out.println("6. Delete at Position");
//             System.out.println("7. Search");
//             System.out.println("8. Display");
//             System.out.println("9. Exit");

//             System.out.print("Enter your choice: ");
//             choice = sc.nextInt();

//             switch (choice) {
//                 case 1:
//                     System.out.print("Enter value: ");
//                     value = sc.nextInt();
//                     list.insertAtBeginning(value);
//                     break;

//                 case 2:
//                     System.out.print("Enter value: ");
//                     value = sc.nextInt();
//                     list.insertAtEnd(value);
//                     break;

//                 case 3:
//                     System.out.print("Enter value and position: ");
//                     value = sc.nextInt();
//                     pos = sc.nextInt();
//                     list.insertAtPosition(value, pos);
//                     break;

//                 case 4:
//                     list.deleteBeginning();
//                     break;

//                 case 5:
//                     list.deleteEnd();
//                     break;

//                 case 6:
//                     System.out.print("Enter position: ");
//                     pos = sc.nextInt();
//                     list.deleteAtPosition(pos);
//                     break;

//                 case 7:
//                     System.out.print("Enter value to search: ");
//                     value = sc.nextInt();
//                     list.search(value);
//                     break;

//                 case 8:
//                     list.display();
//                     break;

//                 case 9:
//                     System.out.println("Exiting...");
//                     sc.close();
//                     return;

//                 default:
//                     System.out.println("Invalid choice!");
//             }
//         }
//     }
// }

