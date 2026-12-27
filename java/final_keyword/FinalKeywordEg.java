package final_keyword;


class A{
    final String name;
    public A(){
        name = "asdf";
    }
    final void sayHello(final String name){
        // name = "RAVI";
        System.out.println("Hello, How are you?");
    }
}

class B extends A {
    
    // void sayHello(){ // cannot override

    // }

}


public class FinalKeywordEg {
    /**
     * final keyword using restrict modificaton for 
     * Class, Mehotd, Variable.
     * 
     * Final class cannot be extended (inherited)
     * 
     * final variable value cannot be changes.
     * 
     * final  method cannot be oveeride.
     * */ 

    public static void main(String[] args) {
        
    }
}
