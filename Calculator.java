import java.util.InputMismatchException;
import java.util.Scanner;
public class Calculator{
    public int add(int a, int b){
        return a+b;
    }
    public double add(double a, double b){
        return a+b;
    }
    public int add(int a, int b, int c){
        return a+b+c;
    }

    public int substract(int a, int b){
        return a-b;
    }
    public double multiply(double a, double b){
        return a*b;
    }
    public double divide(double a, double b){
        if(b==0){
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return (double) a/b;
    }
}


class UserInterface{
    private Scanner sc;
    private Calculator cal;


    public UserInterface(){
        sc = new Scanner(System.in);
        cal = new Calculator();
    }

    public void performAddition(){
        System.out.println("1. Add two integer");
        System.out.println("2. Add two doubles ");
        System.out.println("3. Add three integers");
        System.out.println("Enter your choice:");
        int choice = sc.nextInt();
        switch( choice){
            case 1:
                System.out.println("Enter first number: ");
                int num1 = sc.nextInt();
                System.out.println("Enter second number:");
                int num2 = sc.nextInt();
                System.out.println("Result:" + cal.add(num1, num2));
                break;

            case 2:
                System.out.println("Enter first number:");
                double num3 = sc.nextDouble();
                System.out.println("Enter second number:");
                double num4 = sc.nextDouble();
                System.out.println("Result: " + cal.add(num3, num4));
                break;

            case 3:
                System.out.println("Enter first number:");
                int num5 = sc.nextInt();
                System.out.println("Enter second number:");
                int num6 = sc.nextInt();
                System.out.println("Entr third number:");
                int num7 = sc.nextInt();
                System.out.println("Result:" + cal.add(num5, num6, num7));
                break;
            default:
                System.out.println("Invalid choice");
            }
        }

        public void performSubtraction(){
                System.out.println("Enter first number:");
                int num1 = sc.nextInt();
                System.out.println("Enter second number:");
                int num2 = sc.nextInt();
                System.out.println("Result:" + cal.substract(num1, num2));
            
        }

        public void performMultiplication(){
                System.out.println("Enter first number:");
                double num1 = sc.nextDouble();
                System.out.println("Enter second number:");
                double num2 = sc.nextDouble();
                System.out.println("Result:" + cal.multiply(num1, num2));

        }

        public void performDivision(){
            try{
                System.out.println("Enter dividend:");
                int dividend = sc.nextInt();
                System.out.println("Enter divisor:");
                int divisor = sc.nextInt();
                System.out.println("Result:" + cal.divide(dividend, divisor));
            }catch(ArithmeticException e){
                System.out.println(e.getMessage());
            }
        }

        public void mainMenu(){
            while(true){
                System.out.println("Welcome to the calculator application!!!");
                System.out.println("1. Add Numbers");
                System.out.println("2. Subtract Numbers");
                System.out.println("3. Multiply Numbers");
                System.out.println("4. Divide Numbers");
                System.out.println("5. Exit....");
                System.out.println("Enter your choice::");
                try{
                    int choice = sc.nextInt();
                    switch(choice){
                        case 1:
                           performAddition();
                           break;
                        case 2:
                           performSubtraction();
                           break;
                        case 3:
                           performMultiplication();
                           break;
                        case 4:
                           performDivision();
                           break;
                        case 5:
                           System.out.println("Exiting.......");
                           return;
                        default:
                           System.out.println("Invalid choice !");
                    }
                }catch(InputMismatchException e){
                    System.out.println("Invalid input");
                    sc.next();
                }
            }
        }
        
        public static void main(String[]args){
            UserInterface ui = new UserInterface();
            ui.mainMenu();
        
    }
}


    

