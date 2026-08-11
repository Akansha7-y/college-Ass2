//     class CookingTask extends Thread {
//     private String task;

//     CookingTask(String task) {
//         this.task = task;
//     }

//     public void run() {
//         System.out.println(task + " is being prepared by " +Thread.currentThread().getName());
//     }
// }

// public class multithreading {
//     public static void main(String[] args) {
//         Thread t1 = new CookingTask("Pasta");
//         Thread t2 = new CookingTask("Salad");
//         Thread t3 = new CookingTask("Dessert");
//         Thread t4 = new CookingTask("Rice");
//         t1.start();
//         t2.start();
//         t3.start();
//         t4.start(); ////call run()method to run them concurently  
//     }
// }

// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@important imortant important 

// class EvenThread extends Thread{
//     public void run(){
//         for( int i=2; i<=10; i+=2){
//             System.out.println("Even Thread:"+ i);
//             try {
//                 Thread.sleep(100);
//             } catch (InterruptedException e) {
//                 Thread.currentThread().interrupt();
//             }
//         }

//     }
// }

// class OddThread extends Thread{
//     public void run(){
//         for(int  i=1; i<10; i+=2){
//             System.out.println("Odd Thread:"+i+Thread.currentThread().getName()+"with priority"+Thread.currentThread().getPriority());
//             try {
//                 Thread.sleep(100);
//             } catch (InterruptedException e) {
//             System.out.println(e);
//             }

//         }
//     }
// }
// public class multithreading{
//     public static void main(String[] args) {
//         EvenThread e1 = new EvenThread();
//         OddThread o1 = new OddThread();
//         e1.setPriority(Thread.MIN_PRIORITY);
//         o1.setPriority(Thread.MAX_PRIORITY);

//         e1.start();
//         o1.start();          //setPriority(int newPriority): This method is used to sets the priority of a thread.
//                              // getPriority(): This method is used to returns the current priority of the thread.
//     }
// }


// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// class TicketBooking implements Runnable {
//     @Override
//     public void run() {
        
//         try {                          // Timed waiting
//             Thread.sleep(200); 
//         } catch (InterruptedException e) {
//             e.printStackTrace();
//         }
//  System.out.println("State of bookingThread while mainThread is waiting: " +
//                 multithreading.mainThread.getState());

//         try {                           // Another timed waiting
//             Thread.sleep(100); 
//         } catch (InterruptedException e) {
//             e.printStackTrace();
//         }
//     }
// }

// public class multithreading implements Runnable {
//     public static Thread mainThread;
//     public static multithreading ticketSystem;

//     @Override
//     public void run() {
//         TicketBooking booking = new TicketBooking();
//         Thread bookingThread = new Thread(booking);

//         System.out.println("State after creating bookingThread: " + bookingThread.getState());

//         bookingThread.start();
//         System.out.println("State after starting bookingThread: " + bookingThread.getState());

//         try {
//             Thread.sleep(100);
//         } catch (InterruptedException e) {
//             e.printStackTrace();
//         }

//         System.out.println("State after sleeping bookingThread: " + bookingThread.getState());

//         try {                   // Moves mainThread to waiting state
//             bookingThread.join(); 
//         } catch (InterruptedException e) {
//             e.printStackTrace();
//         }

//         System.out.println("State after bookingThread finishes: " + bookingThread.getState());
//     }

//     public static void main(String[] args) {
//         ticketSystem = new multithreading();
//         mainThread = new Thread(ticketSystem);
//         System.out.println("State after creating mainThread: " + mainThread.getState());
//         mainThread.start();
//         System.out.println("State after starting mainThread: " + mainThread.getState());
//     }
// }