public class __2PrintlnVsPrintVsPrintf {
    
    public static void main(String[] args) {

        /**
         * print : print in same line 
         * println : print in next/new line
         * printf : print dynamic value 
         * 
         * %d = integer
         * @c = character
         * %n = new line
         * %f = float/double
         * %s = String
         * 
         * */ 

        System.out.println("println");
        System.out.print("print");
        String name = "Yuvraj";
        System.out.printf("My name is %s", name);

        int a = 10;
        int b = 20;
        String sum = "Sum";
        System.out.println(a+sum+b);

        System.out.printf("%.3f", 3.322);
    }
}
