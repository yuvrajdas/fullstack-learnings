package static_keyword;


class Student{
    int rollNo;
    static String college = "CCEM";
}

public class __1StaticVariable {


    public static void main(String[] args) {
        
        /**
         * Static : Static keyword used to make method, variable, block belong to the class rather than individual object.
         * 
         * Static variable shared amongs all the objects of the class.
         * Static member cannot access non-static members directly.
         * 
         * */ 
        
        Student s = new Student();
        s.rollNo = 1;

        Student s2 = new Student();
        s2.rollNo = 2;
        
        Student s3 = new Student();
        s3.rollNo = 3;
        
        System.out.println(Student.college);

    }    
}
