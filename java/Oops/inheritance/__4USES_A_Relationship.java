package Oops.inheritance;

class Utility{

    void printDocument(){
        System.out.println("Document printing...");
    }
}

class Student{

    public  void printMyDoc(Utility u){
        u.printDocument();
    }
}

public class __4USES_A_Relationship { // USES-A Relationship =  Dependency
    
    public static void main(String[] args) {
        Utility u = new Utility();
        Student s = new Student();

        s.printMyDoc(u);

    }
}   
