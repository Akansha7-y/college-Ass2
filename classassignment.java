class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException(String m){
        super(m);
    }
}
public class classassignment{
    private double balance;

    public classassignment(double initialBalnce){
        this.balance=initialBalnce;
    }
    public void deposit(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("Deposited:"+amount+"new balance:"+balance);
        }else{
                System.out.println("Invalid deposit amount");
            }
        }

        public void withdraw(double amount) throws InsufficientBalanceException{
            if(amount>0){
                if(amount>balance){
                    throw new InsufficientBalanceException("insufficient balance. Available balance:"+balance);

                }else{
                    balance -=amount;
                    System.out.println("Withdrawal money:"+amount+"Available balance:"+balance);
                }
            }else{
                System.out.println("Invalid withdrawal money!!!");
            }
        }
        public static void main(String[] args) {
            classassignment bank = new classassignment(100000);
            try {
                bank.deposit(200000);
                bank.withdraw(1111);
                bank.withdraw(2222);
            } catch (InsufficientBalanceException e) {
                System.out.println(e.getMessage());
            }
        }
    }

// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ CUSTOM EXCEPTION  NEGATIVE NUMBER EXCEPTION@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// class NegativeNumberException extends Exception{
//     public NegativeNumberException(String m){
//         super(m);
//     }
// }

// public class classassignment{
//     public static double calculateSquareRoot(double number)
//     throws NegativeNumberException{
//     if(number<0){
//         throw new NegativeNumberException("Can not calculate");
//     }
//     return Math.sqrt(number);
// }

// public static void main(String[] args) {
//     try {
//         double number=7;
//         double squareRoot= calculateSquareRoot(number);
//         System.out.println("Square Root of the "+number+"is"+squareRoot);

        
//     } catch (NegativeNumberException e) {
//         System.out.println(e.getMessage());
//     }
// }
// }

// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@PASSWORD VALIDATOR @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// class InvalidPasswordException extends Exception{
//     public InvalidPasswordException(String m){
//         super(m);
//     }
// }

// public class classassignment{
//     public static void validatePassword(String pass)
//     throws InvalidPasswordException{
//     if(pass.length()<8 || !pass.matches("not match")){
//         throw new InvalidPasswordException("Password not strong");
//     }
//     System.out.println("valid password");
// }

// public static void main(String[]args){
//     try {
//         String pass= "Qwerty1234";
//         validatePassword(pass);
//     } catch (InvalidPasswordException e) {
//         System.out.println(e.getMessage());
//     }
// }
// }

// @@@@@@@@@@@@@@@@@@@@ EMAIL EXCEPTION WHEN @ IS NOT IN MAIL@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// class InvalidEmailException extends Exception{
//     public InvalidEmailException(String m){
//         super(m);
//     }
// }

// public class classassignment{
//     public static void validateEmail(String email)
//     throws InvalidEmailException{
//         if(!email.contains("@")|| !email.endsWith("com")){
//             throw new InvalidEmailException("Invalid email please try again");
//         }
//         System.out.println("Email is valid");
//     }

//     public static void main(String[] args) {
//         try {
//             String email= "ak@gmail.com";
//             validateEmail(email);
//         } catch (InvalidEmailException e) {
//             System.out.println(e.getMessage());
//         }
//     }
// }

// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@STUDENT MARKS@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// class MarksOutOfRangeException extends Exception{
//     public MarksOutOfRangeException(String m){
//         super(m);
//     }
// }

// class Student{
//     private String name;
//     private double marks;

//     public Student(String name, double marks)
//     throws MarksOutOfRangeException{
//         this.name = name;
//         setMarks(marks);
//     }

//     public void setMarks(double marks)
//     throws MarksOutOfRangeException{
//         if(marks<0|| marks>100){
//             throw new MarksOutOfRangeException("Marks should be between the 0 and 100");
//         }
//         this.marks = marks;
//     }

//     public void displayDetails(){
//         System.out.println("Name:"+name);
//         System.out.println("Marks:"+marks);
//     }
// }

// public class classassignment{
//     public static void main(String[] args) {
//         try {
//             Student  stu= new Student("aqwdfvgbhui",77);
//             stu.displayDetails();
//         } catch (MarksOutOfRangeException e) {
//             System.out.println(e.getMessage());
//         }
//     }
// }
