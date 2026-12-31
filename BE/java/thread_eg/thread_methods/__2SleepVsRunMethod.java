package thread_eg.thread_methods;

public class __2SleepVsRunMethod  extends Thread {

    public static synchronized void sharedResource(){
 for(int i=0; i<5; i++){
            try{
                Thread.sleep(2000);
                System.out.println(Thread.currentThread().getName()+" "+i);
            }catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }

    public void run(){
        sharedResource();
       
    }
    
    public static void main(String[] args) {
        
        __5SleepVsRunMethod  sr = new __5SleepVsRunMethod();
        sr.run(); // when we use run method directly it treat as normal method.


        __5SleepVsRunMethod  sr2 = new __5SleepVsRunMethod();
        sr2.start(); 


        try {
            Thread.sleep(500); // Give both threads a moment to reach sharedResource()
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("sr state: " + sr.getState());   
        System.out.println("sr2 state: " + sr2.getState());
    
    }
}
