package Oops.abstraction;


abstract class Vehicle{

    public int noOfTyre;
    public void displayTyre(){
        System.out.println("No of tyre is : "+noOfTyre);
    }
    abstract public void start();

}

class Car extends Vehicle{

    @Override
    public void start() { 
        System.out.printf("No of tyre Car start with key");
    }
}

public class AbstractClass {
    
    /**
     * Abstract Class:  An Abract class is a class which declared using "abstract" keyword. We cannot create its object directly.
     * 
     * Note : 
     *  1. Abstract class can have both abstract and concrete method. 
     *  2. abstract keyword is not applicable for variable only applicable for Class and Method.
     * 
     *  
     * Abstract method : Method with no body.
     * Concrete method : Method with body.
     * 
     * */ 

    public static void main(String[] args) {

        Car car = new Car();
        car.noOfTyre = 4;
        car.displayTyre();
        car.start();

        Vehicle v = new Car(); // allowed
    }
}
