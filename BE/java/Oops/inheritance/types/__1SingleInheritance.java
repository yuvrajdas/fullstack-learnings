package Oops.inheritance.types;

class Parent{

    String propertyVal= "2Cr";

    protected  void hairColor(){
        System.out.println("Hair color is black");
    }
}

class Child extends Parent{

}


public class __1SingleInheritance {
    /**
     * 
     * Inheritance: OOPs concept in which one class aquires the property and behaviour of another class using extends keyword
     * 
     * Note: Contructor and private property cannot be inherited.
     * 
     * There are 5 type of inheritance available 
     * 1. Single level inheritance (IS-A relationship)
     * 2. Multilevel inheritance
     * 3. Heirarichial Inheritance
     * 4. Multiple
     * 5. Hybrid
     * 
     * 
     * In java Multiple and Hybrid is not supported.
     * 
     * 
     * IS-A Relationship   (Inheritance)
     * HAS-A Relationship  (Association)
     * USES-A Relationship (Dependecny)
     * 
     * 
     * */

    public static void main(String[] args) {
        Child ch = new Child();
        System.out.println(ch.propertyVal);
    }
    
}
