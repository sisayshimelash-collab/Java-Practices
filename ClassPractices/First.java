package ClassPractices;
class nati{
    String abie;
    int abebe;

    nati(String x, int abebe ){
        this.abie = x;
        this.abebe = abebe;
    }
}


public class First {
    // static final  double pi = 3.14259; 
    public static void main(String[] args) {
    //    System.out.println("pi = " + pi);
    double x = 5, y = 7.4;
     
     System.out.println("sum = " + (x + y));
     System.out.println( "product = " + (x *y));
System.out.println( "Quatient = " + (x /y) );
System.out.println( "difference = " + (x-y));
System.out.println( "module = " + (x%y));

    }

    nati x = new nati("sisay", 5);
}

// Create a class BankAccount with:

// A private double field balance.
// A public constructor that initializes balance.
// Public methods deposit(double amount) and withdraw(double amount) that modify the balance (withdraw should not allow negative balance).
// A public accessor getBalance().
// Write a main method to test it.


// public class BankAccount {
//  public static void main(String[] args) {
    
//  }
// }