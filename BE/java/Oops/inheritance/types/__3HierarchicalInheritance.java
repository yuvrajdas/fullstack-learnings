package Oops.inheritance.types;


class A{

    public void methodOfClassA(){

    }
} 

class B extends A{

}

class C extends A{

}


public class __3HierarchicalInheritance {
    
    public static void main(String[] args) {
        B b = new B();
        C c = new C();
        
        b.methodOfClassA();
        c.methodOfClassA();
    }
}
