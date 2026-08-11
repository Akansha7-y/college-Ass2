// import java.util.Scanner;

// public class Assingment {

//     public static void main(String[] args) {
//          Scanner sc = new Scanner(System.in);   
        
        //1st question:: Atm withdrawal
        // while (true) {
        //     System.out.println("Enter your balance:");
        //     int balance = sc.nextInt();
        //     System.out.println("Balance is" + balance);

        //     System.out.println("Enter Amount for withdrawal:");
        //     int withdraw = sc.nextInt();
        //     System.out.println("withdraw" + withdraw);

        //     if (balance < withdraw) {
        //         System.out.println("Insufficient balance!");
        //         break;
        //     } else {
        //         balance = balance - withdraw;
        //         System.out.println("Successful withdraw" + "Remaining amount" + balance);
        //     }
        //     System.out.println("Press 1 to exit\nPress any other key to continue");
        //     int ch = sc.nextInt();
        //     if (ch == 1) {
        //         break;
        //     }
        // }





        // 2nd Question: Electricity bill
    //     while(true){
    //     System.out.println("Enter the number of units consumed:");
    //     int units = sc.nextInt();
    //     System.out.println(units);
    //     int bill =0;
    //    if(units<=100){
    //       bill=(units)*5;
    //     System.out.println("amount for "+units +"is"+bill);
    //    }
    //     else if ( units>100 && units<=200) {
    //         bill=100*5 +(units-200)*7;
    //         System.out.println("amount for "+units+"is"+bill);
              
    //     }else{
    //         bill = 100*5+100*7+(units-200)*10;
    //         System.out.println("Amount for "+units+"is"+bill);
    //     }
       
    //    System.out.println("Press 1 to exit\nPress any other key to continue");
    //         int ch = sc.nextInt();
    //         if (ch == 1) {
    //             break;
    //         }
    // }
    


//  3rd question: Password guess

// String Password = "1111";
// System.out.println("Enter your Password:");
// String Guess=sc.nextLine();
    
//    for(int i =1; i<=3;i++){
//         if(Guess.equals(Password) ){
//             System.out.println("Your Password is correct !!!");
//             break;
//         }
//         else{
//             System.out.println("Sorry, Please try again ");
//             break;
//         }
//     }




// 4th question::::Table generator

// while(true){
// System.out.println("Enter the number:");

// int num =  sc.nextInt();
// System.out.println(num);
// System.out.println("Table of "+ num+ " is :");
// for (int i = 1; i <= 10; i++) {
//    // System.out.println(num +"x"+ i +" ="+(num*i));
  
//     System.out.println(num*i);
// }
//     System.out.println("Do you want to generate another table ? (yes or no):");
//     String choice = sc.next();
//     if(choice.equalsIgnoreCase("no")){
//        break;
// }
// }
//     sc.close();



    //5th question:::: Grade
      //int total =0;
//      int marks;
// System.out.println("Enter the marks of Mathematics:");
// marks = sc.nextInt();
// total= total+marks;

// System.out.println("Enter the marks of English:");
// marks = sc.nextInt();
// total= total+marks;

// System.out.println("Enter the marks of Computer:");
// marks = sc.nextInt();
// total= total+marks;

// System.out.println("Enter the marks of Science:");
// marks = sc.nextInt();
// total= total+marks;

// System.out.println("Enter the marks of Psycology:");
// marks = sc.nextInt();
// total= total+marks;

// double percentage =(double)total/5;

// // System.out.println("Total marks:"+ total +"/500");
// // System.out.println("Percentage is:"+ percentage);
// if(percentage>=90){
//     System.out.println("Grade : A +");
// }else if (percentage<=90 || percentage>=80){
//     System.out.println("Grade : A");
// }else if (percentage<=80 || percentage>=70){
//     System.out.println("Grade : B+");
// }else if (percentage<=70 || percentage>=60){
//     System.out.println("Grade : B");    
// }else if (percentage<=60 || percentage>=50){
//     System.out.println("Grade : C ");   
// }else if (percentage<=50 || percentage>=40){
//     System.out.println("Grade : D");   
// }else if (percentage<=40 ){
//     System.out.println("Grade : F");  

// }

//  System.out.println("Total marks:"+ total +"/500");
//  System.out.println("Percentage is:"+ percentage);



// 9th question:: how many numbers are odd and even

// System.out.println("Enter the number :");
// int n = sc.nextInt();

// int evenCount = 0; int oddCount = 0;
// for(int i=1; i<n; i++){
//     System.out.println("Enter no. " + i +" :");
//     int number = sc.nextInt();

//     if(number%2==0){
//         evenCount++;
//     }else{
//         oddCount++;
//     }
// }
// System.out.println("Total even number are:"+ evenCount);
// System.out.println("Total odd numbers are:"+ oddCount);

// sc.close();


 
// 6th question Guess number game :::
// Random random = new Random();
//  int n  = random.nextInt(100)+1;
// //  int attempts = 0;
// System.out.println("Random number is:"+n);
// while (true){
//     System.out.println("Enter the number:");
//     int i = sc.nextInt(); 
//     // attempts++;
    
// //int i = sc.nextInt();
//     if ( n==i){
//     System.out.println("Right ! You guess right number.");
//      break;
// } 
//         else{
//         System.out.println("Try again !!");
        
//       }   
//      }
//      sc.close();


// 10th question  calculate simple interest:::
  
// while(true){
//     System.out.println("Enter the  amount:");
//     stringInput = sc.nextLine();
//     if(InputContext.equals.("exit")){
//         break;
//     }
    
// }
// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
 

// while(true){
//     Double principal;
//     Double rate;
//     Double time;
//     System.out.println("Enter the principal: ");
//     principal=sc.nextDouble();
//     System.out.println("Enter the rate: ");
//     rate= sc.nextDouble();
//     System.out.println("Enter the time:  ");
//     time = sc.nextDouble();
//     Double SI= (principal*rate*time)/100;
    

//     System.out.println("The simple intrest is:" +SI);
    
// }





// 8th question menu driven calculator:::
// double num1,num2;
// // 
// System.out.println("Enter the number:");

// num1 = sc.nextDouble();
// num2 = sc.nextDouble();

// System.out.println("Enter the operator(+,-,*,/):");
// char op = sc.next().charAt(0);
// double n = 0;

// switch(op){
//     case '+':
//     n = num1+num2;
//     break;

//     case '-':
//     n = num1-num2;
//     break;

//     case '*':
//     n = num1 * num2;
//     break;

//     case '/':
//     n = num1 /num2;
//     break;
    
//         default:
//             System.out.println("You enter wrong input");
// }

// System.out.println("The final result is :");
// System.out.println();
// System.out.println(num1+" "+ op+" "+ num2+"= "+ n);






// //7th Question::; Bus ticket

// int totalSeats = 40;

// int bookedSeats  = 0;
// boolean[] seats = new boolean[totalSeats];

// System.out.println("Welcome to the bus ticket booking system.");

// while(bookedSeats < totalSeats){
//     System.out.println("\nAvailable seats:"+(totalSeats - bookedSeats));
//     System.out.println("Enter the seat number to book(1-"+totalSeats+")or 0 to exit:");
//     int seatNumber = sc.nextInt();

//     if(seatNumber == 0){
//         System.out.println("Exiting book system. Thank You!!");
//         break;

//     }
//     if(seatNumber >= 1 && seatNumber <= totalSeats){
//         if ( !seats[seatNumber - 1]){
//             seats[seatNumber-1]= true;
//             bookedSeats++;
            
//         System.out.println("Seat"+seatNumber+"booked successfully");
//         }else{
//             System.out.println("Seat"+ seatNumber+"is already booked. Please choose another seat.");

//         }
//     }else{
//         System.out.println("Invalid seat number. Please enter a number between 1 and "+totalSeats+".");
//     }
//    }if(bookedSeats == totalSeats){
// System.out.println("\nAll seats are now booked. Bus if full.");
//         }
//         sc.close();
      
    
    
    
    
    
    
//     }
// }

   




  
  





