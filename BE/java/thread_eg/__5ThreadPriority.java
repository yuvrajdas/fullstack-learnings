package thread_eg;

public class __5ThreadPriority extends Thread{
    
    public void run(){
        System.out.println(Thread.currentThread().getName()+" pririty is  : "+Thread.currentThread().getPriority());
         
    }
    
    public static void main(String[] args) {
        Thread.currentThread().setPriority(MAX_PRIORITY);
        
        System.out.println(Thread.currentThread().getName()+" pririty is  : "+Thread.currentThread().getPriority());
        
        __4ThreadPriority pt = new __4ThreadPriority();
        pt.start();

    }
}
