package thread_eg;

public class __1CreatingThreadUsingThreadClass extends Thread {

    public void run(){
        System.out.println(Thread.currentThread().getName()+" is performing its task");
    }

    public static void main(String[] args) {
        
        __1CreatingThreadUsingThreadClass t = new __1CreatingThreadUsingThreadClass();
        t.start();  
        t.start();  
    }
}
