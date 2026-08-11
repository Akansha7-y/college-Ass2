import java.util.*;

// public class queue {
//     public static void main(String[] args) {
//         Queue<Integer> q = new PriorityQueue<>();

//         q.add(50);
//         q.add(70);
//         q.add(25);
//         q.add(21);
//         q.add(15);
//         q.add(7);
//         q.add(5);

//         System.out.println("Priority elements:"+ q); 
//         q.remove(70);

//         System.out.println("After Remove: " + q);

//         System.out.println("Poll Method: " + q.poll()); //konsa phle remove hone wala hai 

//         System.out.println("Final Queue: " + q);//remove hone k baad queue

//         System.out.println("Head using peek: " + q.peek());  //peek remove nhi krta 1st element ko    
//         System.out.println("Head using element: " + q.element()); 
        
//         System.out.println("Queue after accessing head: " + q);

//         Iterator iterator = q.iterator(); //iterator = ek ek element ko access krna

//         while (iterator.hasNext()) {
//             System.out.print(iterator.next() + " ");
//         }
//         System.out.println();
//         System.out.println("SIZE:"+q.size());
//         System.out.println(q.isEmpty());
//         System.out.println(q.contains(2));

//         // @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

//         Queue<Integer> pq = new LinkedList<>();
//         pq.add(10);
//         pq.offer(20);
//         pq.offer(30);

//         System.out.println("Queue after enqueing:"+ q);
//         int frontElement = pq.peek();
//         System.out.println("Front element peek:"+ frontElement);
//         System.out.println(pq);
//         System.out.println("poll: " + pq.poll());
//         System.out.println(pq);
//         System.out.println(pq.isEmpty());
//         System.out.println("remove: " + pq.remove());
//         System.out.println(pq);
//         pq.clear();
//         System.out.println(pq);
//         System.out.println(pq.isEmpty());

        
//     }
// }
// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

import java.util.HashMap;
import java.util.Map;

public class queue{
    
    public static void main(String[] args){
     
        // Map<String, Integer> m = new HashMap<>();

        // m.put("Geek1", 1);
        // m.put("Geek2", 2);
        // m.put("Geek3", 3);

        // System.out.println("Map elements: " + m);
        Map<String, Integer> mp = new HashMap<>();
        // mp.put("Geek1", 1);
        // mp.put("Geek1", 2);
        // mp.put("Geek2", 3);
        System.out.println("Map elements: " + mp);
/////////////////////////////////////////////////////////////////////////////////////
Map<Integer, String> m = new HashMap<>();
        m.put(1, "Geeks");
        m.put(2, "For");
        m.put(3, "Geeks");
//   Map<String, Integer> mp = new HashMap<>();
        mp.put(new String("Geek1"), 7);
        mp.put(new String("Geek2"), 16);
        mp.put(new String("Geek3"), 15);

        System.out.println(mp.containsKey("Geek1"));
         System.out.println(mp.containsKey("Geek76"));
        System.out.println(mp.containsValue(76));
        System.out.println(mp.containsValue(16));
        System.out.println(mp.entrySet());
        System.out.println(mp.equals(m));
        
        System.out.println(m);
        System.out.println(mp);



    }
}


