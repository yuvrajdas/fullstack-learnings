package Oops;

public class __1Class {

    String name;
    Boolean bool;
    int age;
    float amout;
    double balance;
    

    public void printDefault(){
        System.out.println("default value of String "+name);
        System.out.println("default value of Boolean "+name);
        System.out.println("default value of int "+name);
        System.out.println("default value of float "+name);
        System.out.println("default value of double "+name);
    }
    public static void main(String[] args) {
        /**
         * Class : Class is an user define blueprint or template or prototype used to create objects.
         * */ 

        __1Class c = new __1Class();
        c.printDefault();
        
    }
}
