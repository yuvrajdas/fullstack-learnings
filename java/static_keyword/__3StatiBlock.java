package static_keyword;

class Student1{

    static {
        System.out.println("static block executed");
    }

    public Student1(){
        System.out.println("Constructor Executed");
    }
}

public class __3StatiBlock {
    
    public static void main(String[] args) {
        /**
         * 1. Static block executes first even befor constructor.
         * 2. Static block executes when object is initialized
         * 3. Static block executes only once.
        */
        
        Student1 s = new Student1();
        Student1 s2 = new Student1();
        System.out.println("hello");
        
    }
}
