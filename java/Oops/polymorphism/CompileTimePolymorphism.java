package Oops.polymorphism;



public class CompileTimePolymorphism {

    public void makeSweet(String milk){

        System.out.printf("%s sweet is ready \n", milk);
    }
    
    public void makeTea(String milk, String patti){
        System.out.printf("Tea is ready with %s and %s", milk, patti);
    }

    /**
     * Polymorphism : 
     * 
     * Poly = many
     * Morphism = forms many forms of data.
     * 
     * Object can have defferent form of data and behave differently according to the situation.
     * 
     * In java there are two type of Polymorphism
     * 1. Compile time polymorphism : Achieved using method overloading. (Same method name different arguments)
     * 2. Runtime polymorphism : Achieved using method overridng.
     *
    */

    public static void main(String[] args) {
        CompileTimePolymorphism ctpm = new CompileTimePolymorphism();

        ctpm.makeSweet("Milk");
        ctpm.makeTea("Milk", "TATA Tea");
    }


}
