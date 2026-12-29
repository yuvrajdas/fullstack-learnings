package exception_eg;

public class Test {
    
    public static void main(String[] args) {
        int balance = 500;
        int withdraw = 600;

        try{
            
            if(balance<withdraw){
                throw new __3UserDefineExceptionInsufficientBalance("Insufficient balance");
            }
        }catch(__3UserDefineExceptionInsufficientBalance e){
            System.out.println(e);
        }
    }
}
