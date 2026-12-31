package Oops.inheritance.types;


class A{

    public void classAMethod(){
        System.out.println("I'm method of class A");
    }
}

class B extends A{

    public void classBMethod(){
        System.out.println("I'm method of class B");
    }
}

class C extends B{
 
}


public class __2MultilevelInheritance {
    public static void main(String[] args) {
        C c = new C();
        c.classAMethod();
        c.classBMethod();
    }
}
