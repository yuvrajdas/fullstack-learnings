package static_keyword;

class Calculator{

    int no;

    static void add(int a, int b){
        System.out.println(a+b);
    }

}


public class __2StaticMethod {
    
    public static void main(String[] args) {
        Calculator.add(1, 2);
    }
}
