package Oops.abstraction;

interface Payment{

    void pay();
}

class PaymentService implements  Payment{

    public void pay(){
        System.out.println("pay using UPI");
    }
}

public class __2AbstractionUsingInterfaces {
    
    public static void main(String[] args) {
        
        PaymentService ps = new PaymentService();
        ps.pay();
    }
}
