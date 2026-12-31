
package exception_eg;

public class __2UnckedException {

    public  static void nullPointerExceptionEx() throws NullPointerException{
        __ExceptionEg eeg = null;

        eeg.equals("eeg");
        // try{
        //     eeg.equals("ji");
        // }catch(Exception e){
        //     throw new NullPointerException("null Value");
        // }

    }
    
    public static void main(String[] args) {
        // Unckecked Exception = Runtime exception
        
        nullPointerExceptionEx();

        int numerator[] = {5,10,15,20};
        int denominator[] = {1,2,0,3,4};

        for(int i=0; i<numerator.length; i++){
            // divide(numerator[i], denominator[i]);
        }
    }

    public static void divide(int a, int b){
        try{
            System.out.println(a+"/"+b+" : "+a/b);
        }catch(Exception e){ // Arithmatic Exception
            System.out.println(e);
        }
    }
}