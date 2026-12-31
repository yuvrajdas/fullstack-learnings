package exception_eg;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class __1CheckedException {

    public static void orOtherWays(){
        try(BufferedReader br = new BufferedReader(new FileReader("a.txt"))){ // here once reading complete automatically close the connection
            System.out.println(br.readLine());
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Checked Exception = Compile time excpetion
        BufferedReader br = null;
        try{
              br = new BufferedReader(new FileReader("a.txt"));
            System.out.println(br.readLine());
        }catch(Exception e){
            
        }finally{
            if(br!=null){
                try{
                    br.close();
                }catch(IOException e){
                    System.out.println(e.getMessage());
                }
            }
        }

        orOtherWays();
        
    }
}
