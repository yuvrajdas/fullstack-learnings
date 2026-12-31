package Oops.polymorphism;


class Animal{
    
    void sound(){
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal{
    
    @Override
    void sound(){
        System.out.println("Dog Barks");
    }
}


public class RunTimePolymorphism {

    public static void main(String[] args) {
        /**
         * Runtime Polymorphism:
         * Achieved using method overriding.
         *
         * Conditions:
         * 1. Same method name.
         * 2. Same number and type of parameters.
         * 3. Inheritance must be present.
         * 4. The child class provides its own implementation
         *    of the parent class method.
         */

        Dog dog = new Dog();
        dog.sound();
    }
}
