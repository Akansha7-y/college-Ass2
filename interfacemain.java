// interface Bank{
//     static final double INTEREST_RATE  = 5;
//     double calculatEInterest(int amount);
// }

// class SBI implements Bank{
//     @Override
//     public  double calculatEInterest(int amount){
//         return (amount*INTEREST_RATE*1)/100;
//     }
// }

// class HDFC implements Bank{
//     @Override
//     public double calculatEInterest(int amount){
//         return(amount*INTEREST_RATE*1)/100;
//     }
// }

// public class interfacemain{
//     public static void main(String[]args){
//         SBI sbi = new SBI();
//         HDFC hdfc = new HDFC();

//         int amount = 100000;

//         System.out.println("SBI Interest:"+ sbi.calculatEInterest(amount));
//         System.out.println("HDFC Interest:"+ hdfc.calculatEInterest(amount));

//         System.out.println("Interest Rate"+ Bank.INTEREST_RATE);
//     }
// }



// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@

// interface Shape{
//     static void areaInfo(){
//         System.out.println("This method provides information about the area of shape.");
//     }
// }

// interface Drawable{
//     String COLOR = " Red ";

// }

// class Circle implements Shape, Drawable{
//     double  radius;
//     Circle(double radius){
//         this.radius = radius;
//     }

//     public void displayArea(){
//         double area = 3.14*radius*radius;
//         System.out.println("Area of circle is:"+ area);
//         System.out.println("Color of circle is :"+COLOR);
//     }
    
// }

// public class Shapeeeee{
//     public static void main(String[] args) {
//         Circle c = new Circle(5);

//         Shape.areaInfo();
//         c.displayArea();
//         // System.out.println("Drawable color:"+ Drawable.COLOR);
//     }
// }


// @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@##############################
class Employee {
   
    private int ID;
    private String name;
    private int age;
    private static int nextId = 1;  
   
    public Employee(String name, int age) {
      
        this.name = name;
        this.age = age;
        this.ID = nextId++;
    }
   
    public void show()
    {
        System.out.println("Id=" + ID + "\nName=" + name + "\nAge=" + age);
    }
   
    public void showNextId()
    {
        System.out.println("Next employee id will be="+ nextId);
    }
   
    protected void finalize(){
         --nextId;
    }
}
 
public class interfacemain {
    public static void main(String[] args) {
      
        Employee E = new Employee("A1", 7);
        Employee F = new Employee("B2", 25);
        Employee G = new Employee("C3", 34);
        E.show();
        F.show();
        G.show();
        E.showNextId();
        F.showNextId();
        G.showNextId();
 
        {
            Employee X = new Employee("A4", 23);
            Employee Y = new Employee("A5", 21);
            X.show();
            Y.show();
            X.showNextId();
            Y.showNextId();
            X = Y = null;
            System.gc();
            // System.runFinalization();
        }
        E.showNextId();
    }
}