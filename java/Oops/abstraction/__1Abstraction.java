package Oops.abstraction;

abstract class Vehicle{
    
    public int noOfTyre;
    void printTyres(){
        System.out.println("NO of tyres is "+noOfTyre);
    }
    abstract void start();
}

class Car extends Vehicle{

    public void start(){
        System.out.println("Car start with key");
    }
}


public class __1Abstraction {
    
    /**
     * Abstraction : Hiding the implementation details and showing only functionality to the user
     * 
     * Abstraction can be achieved using 
     * 1. Abstract class (Abstraction can be achieve 0 - 100%)
     * 2. interface (Abstraction can be achieve 100%)
     * 
     * */
    
    public static void main(String[] args) {
        
        Car car = new Car();
        car.noOfTyre = 4;
        car.printTyres();
        car.start();
    }
}
