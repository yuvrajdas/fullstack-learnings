package interface_eg;


interface Payment {
    abstract public void pay();
 
    default void defaultMethod(){
        System.out.println("I'm Default method");
    }

    private void privateMethod(){ 
        System.out.println("I'm private method");
    }

    public static void staticMethod(){
        System.out.println("I'm Static Method");
    }

}

interface Cibil {
    public static final int cibilScore = 500; // if we don't write public static final then also cibilScore will be public static final
    void cibilCheck();
}


class Bank implements Cibil, Payment{ // multiple inheritance;

    @Override
    public void cibilCheck() { 
        System.out.println("Bank is checking users CIBIL Score");
    }

    @Override
    public void pay() {
        System.out.println("Bank is paying loan to the customer");
    }
}


public class __1InterfaceEx {

    /**
     * Interface: Interface is a blueprint that defines what class must do but does not define how to do.
     *  
     * 1. It is used to achieve abstraction
     * 2. Using iterface mulitple inheritance can be achieved.
     * 
     * Note : 
     * 1. We cannot create object of an interface.
     * 2. Interface methods without body are by default "public abstract"
     * 3. Interface variables are by default "public static final"
     * 4. A Class can implements mulitple interfaces
     * 5. Interfaces can also have default, static and private methods with body (private method can only be access withing the interface)
     * 
     * */ 


    public static void main(String[] args) {
        Bank b = new Bank();
        System.out.println(b.cibilScore); 
        b.defaultMethod();
        Payment.staticMethod();

    }
}
