// import java.util.*;
// public class collections{
//     List<String> list = new ArrayList<>();

//     public static void main(String[] args) {
//         List<String> list= new ArrayList<>();
//         Collections.sort(list);

//         list.add("Java");
//         list.add("Python");
//         list.add("CPP");

//         System.out.println("Languages:");

//         for(String lang: list){
//             System.out.print(lang+" ");
//         }
//         System.out.println(list.get(0));
//         System.out.println(list.set(0, "PHP"));
        
//         System.out.println(list.get(0));
//         System.out.println(list.remove(2));
         
//         for(String l: list){
//             System.out.print(l + " ");
//         }
//         System.out.println(list.contains("Python"));
//         System.out.println("Index of Java"+ list.indexOf("Java"));

//         for(String e : list) {
//             System.out.print(e + " ");
//         }

//     }
// }

// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

import java.util.Stack;

public class collections {
    public static void main(String[] args) {
        // Create a Stack
        Stack<Integer> stack = new Stack<>();
// Push elements onto the stack
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Stack after pushes: " + stack);
// Peek the top element
        System.out.println("Top element (peek): " + stack.peek());
// Pop an element from the stack
        int poppedElement = stack.pop();
        System.out.println("Popped element: " + poppedElement);
        System.out.println("Stack after pop: " + stack);
// Check if the stack is empty
        System.out.println("Is stack empty? " + stack.isEmpty());
// Search for an element in the stack
        int position = stack.search(10); // Returns 1-based position
        System.out.println("Position of 10 in stack: " + (position != -1 ? position : "Not found"));
    }
}
