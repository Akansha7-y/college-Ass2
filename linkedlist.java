// import java.util.LinkedList;
// public class linkedlist{
//     public static void main(String[] args) {
//         LinkedList<String>l = new LinkedList<String>();

//         l.add("One");
//         l.add("Two");
//         l.add("Three");
//         l.add("Four");
//         l.add("Five");
//         l.add("Six");
//         l.add("Seven");

//         System.out.println(l);

//         l.set(1, "do");
//         System.out.println("Updated linked list:"+l +" ");

//         l.remove(1);
//         System.out.println("After index removal:"+" " + l +" ");

//         l.remove("Third");
//         System.out.println("After the object removal:"+" "+ l);

//         for(String str:l) //for each loop
//         System.out.println(str +" ");

//         for(int i =0; i<l.size(); i++){
//             System.out.print(l.get(i)+" ");
//         }

//         System.out.println(l.contains("Four"));
//     }
// }


// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

import java.util.*;


// public class set {
//     public static void main(String[] args) {
//        HashSet<Integer> hs = new HashSet<>();
     
//        hs.add(1);
//        hs.add(5);
//        hs.add(2);
//        hs.add(3);
//        hs.add(2);

//        System.out.println("Hash size:"+ hs.size());
//         System.out.println(" Hash Set elements:"+hs);
//         hs.remove(1);
//         System.out.println("Hash set removing element:"+ hs);

//         System.out.println("B exists in set:"+hs.remove("B"));

//         System.out.print("Using iterator : ");
//         Iterator<Integer> iterator = hs.iterator();
      
//       	// Traversing HashSet
//         while (iterator.hasNext())
//             System.out.print(iterator.next() + ", ");

//         System.out.println();

//         // Using enhanced for loop to iterate Over the HashSet
//         System.out.print("Using enhanced for loop : ");
//         for (Integer element : hs)
//             System.out.print(element + " , ");
//     }
// }

// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

import java.util.TreeSet;

public class linkedlist{
    public static void main(String args[]) 
    {
        TreeSet<Integer> t = new TreeSet<>();
        t.add(2);
        t.add(5);
        t.add(15);
        t.add(50);
        t.add(7);
        t.add(9);
        t.add(25);
        System.out.println("TreeSet elements: " + t);
    }
}