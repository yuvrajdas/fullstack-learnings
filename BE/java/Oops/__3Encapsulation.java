package Oops;

public class __3Encapsulation {
    
    private double balance;

    public void depositeAmount(long amount){
        if(amount<=0){
            System.out.println("invalid amount");
            return;
        }
        balance+=amount;
    }


    public void withdrawAmount(long amount){
        if(balance<amount){
            System.out.println("Insufficient balance");
            return ;
        }
        balance-=amount;
    }

    public static void main(String[] args) {
        /**
         * Encapsulation: It is process fo wrapping a data (variable) and methods into a single unit and restricting the direct access to the data using access modifier.
        */
    }
}


/**
 * Inner__3Encapsulation
 */
class Inner__3Encapsulation {

    public static void main(String[] args) {
        __3Encapsulation e = new __3Encapsulation();
        e.depositeAmount(4000);
        e.withdrawAmount(5000);
    }
    
}