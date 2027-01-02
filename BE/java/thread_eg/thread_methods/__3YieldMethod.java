package thread_eg.thread_methods;

public class __3YieldMethod extends Thread {

    public void run(){
 for(int i=0; i<5; i++){
            Thread.yield();
            System.out.println(Thread.currentThread().getName()+" "+i);
        }
    }
    
    public static void main(String[] args) {
        
        /**
         * Yied Method: Temporarly pauses the current thread execution and give chance to execute another thread.
         * 
         * 
         * */ 
     

        __3YieldMethod ym = new __3YieldMethod();
        ym.start();

        for(int i=0; i<5; i++){
            Thread.yield();
            System.out.println("main thread : "+i);
        }
    }
}
